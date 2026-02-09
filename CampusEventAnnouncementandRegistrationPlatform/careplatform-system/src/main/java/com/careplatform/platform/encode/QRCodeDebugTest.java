package com.careplatform.platform.encode;

/**
 * 二维码调试测试类
 * 用于直接测试二维码生成逻辑，查看调试信息
 */
public class QRCodeDebugTest {
    
    public static void main(String[] args) {
        try {
            System.out.println("QRCodeDebugTest: Starting QR code generation test...");
            // 直接调用二维码生成方法
            QRCodeTest.testWebsiteQRCode();
            System.out.println("QRCodeDebugTest: QR code generation completed successfully!");
        } catch (Exception e) {
            System.err.println("QRCodeDebugTest: Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}