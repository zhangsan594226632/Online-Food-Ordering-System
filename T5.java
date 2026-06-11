package com.demo1;

import java.io.*;

public class T5 {

    /**
     * 耗时:12857毫秒
     * 耗时:3080毫秒
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {
        long start=System.currentTimeMillis();
        // 1.创建流对象
        File f=new File("C:/123/ideaIU-2024.1.1.zip");
        // 1.1 指定数据源
        BufferedInputStream bis=new BufferedInputStream(new FileInputStream(f));
        // 1.2 指定目的地
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("C:/456/ideaIU-2024.1.1.zip"));
        // 2.读写数据
        // 2.1 定义数组
        byte[] b = new byte[1024];
        // 2.2 定义长度
        int len;
        // 2.3 循环读取
        while ((len = bis.read(b)) != -1) {
            // 2.4 写出数据
            bos.write(b, 0, len);
        }
        // 3.关闭资源
        bis.close();
        bos.close();
        System.out.println("复制成功！");
        if(f.exists()){
            f.delete();
        }
        long end=System.currentTimeMillis();
        System.out.println("图片移动成功！耗时:"+(end-start)+"毫秒");
    }
}
