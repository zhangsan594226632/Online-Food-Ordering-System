package com.demo1;

import java.io.FileOutputStream;
import java.io.IOException;

/**
 * 字节输出流
 */
public class T1 {
    public static void main(String[] args) {
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream("C:/0327/我的文件.txt", true);
            String message = "我是一个好男人";
            byte[] bytes = message.getBytes();
            fos.write(bytes, 0, bytes.length);
            fos.write('a');
            fos.write(97 - 32);  //A
            fos.write('X');
            fos.write('Y');
            // 写出一个换行, 换行符号转成数组写出
            fos.write("\r\n".getBytes());
            fos.write('X');
            fos.write('Y');
            //刷新缓冲区
            fos.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (fos != null) {
                    //关闭流
                    fos.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("程序结束!");
    }
}