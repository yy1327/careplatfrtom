package com.careplatform.platform.encode;



import java.awt.image.BufferedImage;
import com.careplatform.platform.encode.ImageUtils;


public class QRCodeTest {

    /**
     * 测试生成带网站跳转功能的二维码（修复版本号过小问题）
     */
    // 重载方法：默认使用D:/ruoyi/uploadPath作为上传根路径
    public static void testWebsiteQRCode() throws Exception {
        // 默认上传路径（与RuoYi配置保持一致）
        String defaultUploadRootPath = "D:/ruoyi/uploadPath";
        testWebsiteQRCode(defaultUploadRootPath);
    }

    // 主方法：接受上传根路径参数
    public static void testWebsiteQRCode(String uploadRootPath) throws Exception {
        System.out.println("===== QRCodeTest.testWebsiteQRCode() START =====");
        System.out.println("uploadRootPath: " + uploadRootPath);
        
        // 目标网站URL（可替换为你自己的链接）
        String content = "http://47.94.211.51:82/login?redirect=/index";
        int level = 0; // 纠错级别 L（0=L,1=M,2=Q,3=H）
        int mode = 3; // UTF-8编码模式，适配URL中的特殊字符
        // 核心修改：将版本号从1改为2（或更大，如3，确保容纳URL）
        int versionNumber = 3;
        
        // 生成唯一的图片文件名，使用当前时间戳确保唯一性
        String fileName = "1.png";
        
        // 保存到系统上传目录下的sign子目录
        String uploadPath = uploadRootPath + "/sign/";
        String path = uploadPath + fileName;
        
        System.out.println("uploadPath: " + uploadPath);
        System.out.println("Full image path: " + path);
        
        // 确保目录存在
        java.io.File directory = new java.io.File(uploadPath);
        System.out.println("Directory exists? " + directory.exists());
        if (!directory.exists()) {
            System.out.println("Creating directory: " + uploadPath);
            if (directory.mkdirs()) {
                System.out.println("Directory created successfully.");
            } else {
                System.out.println("Failed to create directory.");
                throw new RuntimeException("Failed to create directory: " + uploadPath);
            }
        }

        System.out.println("Step 1: Creating QRCode instance...");
        // 创建二维码实例（此时版本号足够，不会再抛异常）
        QRCode qr = new QRCode(content, level, mode, versionNumber);
        System.out.println("Step 1 completed: QRCode instance created.");
        
        System.out.println("Step 2: Checking QRCode.Matrix...");
        if (qr.Matrix == null) {
            System.out.println("ERROR: QRCode.Matrix is null!");
            throw new NullPointerException("QRCode.Matrix is null");
        }
        System.out.println("Step 2 completed: QRCode.Matrix is not null.");
        System.out.println("Matrix dimension: " + qr.Matrix.length);

        System.out.println("Step 3: Converting matrix to image...");
        // 转换为图片并保存
        BufferedImage image = ImageUtils.qrMatrix2Image(qr.Matrix, 10);
        System.out.println("Step 3 completed: Image created.");
        System.out.println("Image width: " + image.getWidth());
        System.out.println("Image height: " + image.getHeight());
        
        System.out.println("Step 4: Saving image to path: " + path);
        ImageUtils.saveImage(image, path);
        System.out.println("Step 4 completed: Image saved.");
        
        // 验证图片是否保存成功
        java.io.File savedFile = new java.io.File(path);
        if (savedFile.exists()) {
            System.out.println("Image verification: SUCCESS - File exists.");
            System.out.println("File size: " + savedFile.length() + " bytes");
        } else {
            System.out.println("Image verification: FAILURE - File does not exist!");
            throw new RuntimeException("Image file was not saved successfully: " + path);
        }
        System.out.println("===== QRCodeTest.testWebsiteQRCode() END =====");
    }
}