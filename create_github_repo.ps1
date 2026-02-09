$ErrorActionPreference = 'Stop'
if (-not $env:GITHUB_TOKEN) {
  Write-Output "NO_TOKEN"
  exit 1
}
$token = $env:GITHUB_TOKEN
try {
  $user = (Invoke-RestMethod -Headers @{Authorization = "token $token"; 'User-Agent' = 'powershell'} -Uri 'https://api.github.com/user').login
} catch {
  Write-Output "AUTH_FAIL"
  Write-Output $_.Exception.Message
  exit 1
}
$body = @{ name = 'careplatform'; description = 'CampusEventAnnouncementandRegistrationPlatform'; private = $false } | ConvertTo-Json
try {
  $repo = Invoke-RestMethod -Method Post -Headers @{Authorization = "token $token"; 'User-Agent' = 'powershell'} -Uri 'https://api.github.com/user/repos' -Body $body -ContentType 'application/json'
  Write-Output "CREATED"
  Write-Output $user
  Write-Output $repo.clone_url
  Write-Output $repo.html_url
} catch {
  $err = $_.Exception.Response
  if ($err -ne $null) {
    $resp = (New-Object System.IO.StreamReader($err.GetResponseStream())).ReadToEnd() | ConvertFrom-Json
    if ($resp.message -like '*name already exists*') {
      $existing = Invoke-RestMethod -Headers @{Authorization = "token $token"; 'User-Agent' = 'powershell'} -Uri "https://api.github.com/repos/$user/careplatform"
      Write-Output "EXISTS"
      Write-Output $user
      Write-Output $existing.clone_url
      Write-Output $existing.html_url
      exit 0
    }
  }
  Write-Output "ERROR"
  Write-Output $_.Exception.Message
  exit 1
}
