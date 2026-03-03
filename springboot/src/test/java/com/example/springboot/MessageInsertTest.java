//package com.example.springboot;
//
//import com.example.mapper.MessageMapper;
//import com.example.pojo.Message;
//import jakarta.annotation.Resource;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.util.Date;
////@SpringBootTest
//@DataJpaTest
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//public class MessageInsertTest {
//    @Resource
//    private MessageMapper messageMapper;
////    @Test
////    public void testInsert() {
////        Message message = new Message();
////        message.setReceiverId(1);
////        message.setReceiverType("user");
////        message.setContent("你好");
////        message.setCreateTime(new Date());
////        message.setStatus("0");
////        messageMapper.insert(message);
////    }
//}
