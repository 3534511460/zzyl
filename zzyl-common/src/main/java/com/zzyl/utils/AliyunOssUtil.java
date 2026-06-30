package com.zzyl.utils;

import com.aliyun.oss.*;
import com.aliyun.oss.common.auth.DefaultCredentialProvider;
import com.aliyun.oss.common.comm.SignVersion;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import lombok.SneakyThrows;

import java.io.InputStream;

/**
 * 阿里云工具类
 */
public class AliyunOssUtil {

    /**
     * 文件上传
     */
    @SneakyThrows//抑制异常，抓方法的异常
    public static String uploadFile(InputStream inputStream, String fileName) {
        // 从环境变量或配置文件获取访问凭证
        String accessKeyId = System.getenv().getOrDefault("OSS_ACCESS_KEY_ID", "your-access-key-id");
        String accessKeySecret = System.getenv().getOrDefault("OSS_ACCESS_KEY_SECRET", "your-access-key-secret");
        String bucketName = "zzyl20260421";
        String region = "cn-beijing";
        String endpoint = "oss-cn-beijing.aliyuncs.com";

        // 创建凭证提供者
        DefaultCredentialProvider provider = new DefaultCredentialProvider(accessKeyId, accessKeySecret);

        // 配置客户端参数
        ClientBuilderConfiguration clientBuilderConfiguration = new ClientBuilderConfiguration();
        // 显式声明使用V4签名算法
        clientBuilderConfiguration.setSignatureVersion(SignVersion.V4);

        // 初始化OSS客户端
        OSS ossClient = OSSClientBuilder.create().credentialsProvider(provider).clientConfiguration(clientBuilderConfiguration).region(region).endpoint(endpoint).build();

        try {
            // 创建PutObjectRequest对象。
            PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, fileName, inputStream);
            // 创建PutObject请求。
            PutObjectResult result = ossClient.putObject(putObjectRequest);
        } catch (OSSException oe) {
            System.out.println("Caught an OSSException, which means your request made it to OSS, " + "but was rejected with an error response for some reason.");
            System.out.println("Error Message:" + oe.getErrorMessage());
            System.out.println("Error Code:" + oe.getErrorCode());
            System.out.println("Request ID:" + oe.getRequestId());
            System.out.println("Host ID:" + oe.getHostId());
        } catch (ClientException ce) {
            System.out.println("Caught an ClientException, which means the client encountered " + "a serious internal problem while trying to communicate with OSS, " + "such as not being able to access the network.");
            System.out.println("Error Message:" + ce.getMessage());
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }

        return "https://" + bucketName + "." + endpoint + "/" + fileName;
    }


}
