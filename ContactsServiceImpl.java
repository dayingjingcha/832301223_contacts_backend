package com.contact.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.contact.entity.Contacts;
import com.contact.mapper.ContactsMapper;
import com.contact.dto.ContactDTO;
import com.contact.service.ContactsService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ContactsServiceImpl extends ServiceImpl<ContactsMapper, Contacts> implements ContactsService {

    @Override
    public boolean addContact(ContactDTO dto) {
        // DTO转实体类
        Contacts contacts = new Contacts();
        BeanUtils.copyProperties(dto, contacts); // 复制属性（字段名一致时）
        // 手动设置时间（也可通过MyBatis-Plus自动填充功能实现）
        contacts.setCreateTime(LocalDateTime.now());
        contacts.setUpdateTime(LocalDateTime.now());
        return save(contacts); // 调用父类方法保存
    }

    @Override
    public boolean updateContact(ContactDTO dto) {
        Contacts contacts = new Contacts();
        BeanUtils.copyProperties(dto, contacts);
        contacts.setUpdateTime(LocalDateTime.now()); // 更新时间戳
        return updateById(contacts); // 按ID更新
    }

    @Override
    public List<Contacts> searchContacts(String keyword) {
        // 模糊查询：姓名包含关键词 或 手机号包含关键词
        LambdaQueryWrapper<Contacts> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(Contacts::getName, keyword)
                    .or()
                    .like(Contacts::getPhone, keyword);
        return list(queryWrapper); // 执行查询并返回结果
    }
}