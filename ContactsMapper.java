package com.contact.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.contact.entity.Contacts;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactsMapper extends BaseMapper<Contacts> {
    // 继承MyBatis-Plus的BaseMapper，已包含以下方法：
    // insert(实体)：添加
    // updateById(实体)：按ID更新
    // removeById(ID)：按ID删除
    // getById(ID)：按ID查询
    // list()：查询所有
    // 若需自定义SQL，可在此添加方法并在Mapper XML中实现
}