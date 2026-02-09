package com.careplatform.platform.encode;

/**
 * 二维码生成测试类
 * 用于直接测试二维码生成逻辑，定位图片无法生成到指定路径的问题
 */
public class QRCodeGenerationTest {
    
    public static void main(String[] args) {
        testQRCodeGeneration();
    }
    
    /**
     * 测试二维码生成功能
     */
    public static void testQRCodeGeneration() {
        try {
            System.out.println("===== 开始测试二维码生成 =====");
            
            // 使用配置的上传路径
            String uploadPath = "D:/ruoyi/uploadPath";
            System.out.println("测试上传路径: " + uploadPath);
            
            // 调用二维码生成方法
            QRCodeTest.testWebsiteQRCode(uploadPath);
            
            System.out.println("===== 二维码生成测试成功 =====");
        } catch (Exception e) {
            System.err.println("===== 二维码生成测试失败 =====");
            System.err.println("错误信息: " + e.getMessage());
            System.err.println("详细堆栈:");
            e.printStackTrace();
        }
    }
}