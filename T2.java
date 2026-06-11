package com.demo1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * 字节流处理字符数据，中文有可能会乱码
 */
public class T2 {
    public static void main(String[] args) {

        try {
            FileInputStream fis = new FileInputStream("C:/0327/我的文件.txt");
            //int data = fis.read();  // 从此输入流中读取一个数据字节 如果返回-1表示读取到末尾
            //System.out.print((char) data);

            //data = fis.read();  // 从此输入流中读取一个数据字节 如果返回-1表示读取到末尾
            //System.out.print((char) data);

            //data = fis.read();  // 从此输入流中读取一个数据字节 如果返回-1表示读取到末尾
            //System.out.print((char) data);

            byte[] datas = new byte[1024]; //1024byte=1KB
            int read = fis.read(datas);
            while(read!=-1){
                System.out.print(new String(datas,0,read));
                read = fis.read(datas);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
