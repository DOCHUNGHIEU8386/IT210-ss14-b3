package com.example.it210ss14b3;


import com.example.flashsale.service.FlashSaleService;

public class MainApp {

    public static void main(String[] args) {

        FlashSaleService service = new FlashSaleService();

        // giả lập nhiều người mua cùng lúc
        for (int i = 0; i < 10; i++) {
            new Thread(() -> {
                service.buyNow(1L);
            }).start();
        }
    }
}