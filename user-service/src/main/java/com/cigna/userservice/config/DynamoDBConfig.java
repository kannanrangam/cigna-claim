/*
package com.cigna.userservice.config;

import com.amazonaws.services.dynamodbv2.model.ResourceNotFoundException;
import com.cigna.userservice.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

import java.net.URI;

@Configuration
public class DynamoDBConfig {

    @Value("${amazon.dynamodb.endpoint}")
    private String amazonDynamoDBEndpoint;

    @Value("${amazon.aws.accessKey}")
    private String amazonAWSAccessKey;

    @Value("${amazon.aws.secretKey}")
    private String amazonAWSSecretKey;

    @Value("${amazon.aws.region}")
    private String amazonAWSRegion;

    // DynamoDbClient bean
    @Bean
    public DynamoDbClient dynamoDbClient() {
        System.out.println("Initializing DynamoDbClient...");
        return DynamoDbClient.builder()
                .endpointOverride(URI.create(amazonDynamoDBEndpoint))
                .region(Region.of(amazonAWSRegion))
                .credentialsProvider(
                        StaticCredentialsProvider.create(
                                AwsBasicCredentials.create(amazonAWSAccessKey, amazonAWSSecretKey)
                        )
                )
                .build();
    }

    @Bean
    public CommandLineRunner createTable(DynamoDbEnhancedClient enhancedClient) {
        return args -> {
            DynamoDbTable<User> table = enhancedClient.table("Users", TableSchema.fromBean(User.class));
            try {
                table.describeTable();
            } catch (ResourceNotFoundException e) {
                table.createTable();
                System.out.println("Table 'Users' created!");
            }
        };
    }


    // Optional: DynamoDbEnhancedClient for object mapping
    @Bean
    public DynamoDbEnhancedClient dynamoDbEnhancedClient(DynamoDbClient dynamoDbClient) {
        return DynamoDbEnhancedClient.builder()
                .dynamoDbClient(dynamoDbClient)
                .build();
    }
}
*/
