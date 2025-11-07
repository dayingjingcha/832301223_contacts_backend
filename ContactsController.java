package com.contact.controller;

import com.contact.common.Result;
import com.contact.dto.ContactDTO;
import com.contact.entity.Contacts;
import com.contact.service.ContactsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts") // 接口统一前缀（与前端Axios请求路径对应）
public class ContactsController {

    @Autowired
    private ContactsService contactsService;

    /**
     * 添加联系人（POST请求）
     */
    @PostMapping
    public Result<?> addContact(@Validated @RequestBody ContactDTO dto) {
        boolean success = contactsService.addContact(dto);
        return success ? Result.success("添加成功") : Result.error("添加失败");
    }

    /**
     * 更新联系人（PUT请求）
     */
    @PutMapping("/{id}")
    public Result<?> updateContact(
            @Validated @RequestBody ContactDTO dto,
            @PathVariable Integer id // 路径参数：联系人ID
    ) {
        dto.setId(id); // 确保DTO的ID与路径ID一致
        boolean success = contactsService.updateContact(dto);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }

    /**
     * 删除联系人（DELETE请求）
     */
    @DeleteMapping("/{id}")
    public Result<?> deleteContact(@PathVariable Integer id) {
        boolean success = contactsService.removeById(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }

    /**
     * 查询所有联系人（GET请求）
     */
    @GetMapping
    public Result<List<Contacts>> getAllContacts() {
        List<Contacts> contactsList = contactsService.list();
        return Result.success(contactsList);
    }

    /**
     * 搜索联系人（GET请求）
     */
    @GetMapping("/search")
    public Result<List<Contacts>> searchContacts(
            @RequestParam String keyword // 查询参数：搜索关键词
    ) {
        List<Contacts> contactsList = contactsService.searchContacts(keyword);
        return Result.success(contactsList);
    }
}