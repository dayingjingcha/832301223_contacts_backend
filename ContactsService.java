package com.contact.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.contact.entity.Contacts;
import com.contact.dto.ContactDTO;
import java.util.List;

public interface ContactsService extends IService<Contacts> {
    // 添加联系人
    boolean addContact(ContactDTO dto);

    // 更新联系人
    boolean updateContact(ContactDTO dto);

    // 搜索联系人（按姓名/手机号模糊匹配）
    List<Contacts> searchContacts(String keyword);
}