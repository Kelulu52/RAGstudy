package org.atatame.diabetesdetectionproject.utils;

import io.minio.*;
import io.minio.http.Method;
import io.minio.messages.Item;
import org.atatame.diabetesdetectionproject.config.MinioConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Component
public class minioUtil {

    @Autowired
    private MinioConfig minioConfig;

    @Autowired
    private MinioClient minioClient;

    // 上传图片 返回url
    @Transactional
    public String uploadImage(MultipartFile file) throws Exception {
        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename != null ? originalFilename.substring(originalFilename.lastIndexOf(".")) : "";
        //获得文件扩展名
        String fileName = UUID.randomUUID() + "_" + System.currentTimeMillis() + fileExtension;
        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(minioConfig.getBucketName())
                        .object(fileName)
                        .stream(file.getInputStream(), file.getSize(), -1)
                        .contentType(file.getContentType())
                        .build());
        return minioConfig.getUrl() + "/" + minioConfig.getBucketName() + "/" + fileName;
    }






    // 下载图片
    public InputStream downloadImage(String fileName) throws Exception {
        return minioClient.getObject(
                GetObjectArgs.builder()
                        .bucket(minioConfig.getBucketName())
                        .object(fileName)
                        .build());
    }

    // 删除图片
    public void deleteImage(String url) throws Exception {
        String fileName=url.substring(url.lastIndexOf("/")+1);
        minioClient.removeObject(
                RemoveObjectArgs.builder()
                        .bucket(minioConfig.getBucketName())
                        .object(fileName)
                        .build());
    }

    //获得所有图片的名字
    public List<String> listImagesName() throws Exception {
        Iterable<Result<Item>> objects = minioClient.listObjects(ListObjectsArgs.builder()
                .bucket(minioConfig.getBucketName())
                .build());
        List<String>objectNames  = new ArrayList<>();
        for (Result<Item> result : objects) {
            Item item = result.get();
            objectNames .add(item.objectName());
        }
        return objectNames ;
    }

    public List<String> listAllUrl() throws Exception {
        Iterable<Result<Item>> objects = minioClient.listObjects(ListObjectsArgs.builder()
                .bucket(minioConfig.getBucketName())
                .build());
        List<String>objectNames  = new ArrayList<>();
        for (Result<Item> result : objects) {
            Item item = result.get();
            if (!item.isDir()) { // Check if it's a file, not a directory
                String objectName = item.objectName();
                String imageUrl = minioConfig.getUrl() + "/" + minioConfig.getBucketName() + "/" + objectName;
                objectNames.add(imageUrl);
            }
        }
        return objectNames ;
    }

    //通过名字找url
    public String getUrlByName(String fileName) throws Exception {
        return minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                        .bucket(minioConfig.getBucketName())
                        .object(fileName)
                        .method(Method.GET)
                        .build());
    }
}
