/**
 * 通过用户名查询用户对象
 *  1. 定义sql语句
 *  2. 设置参数集合
 *  3. 调用BaseDao的查询方法
 * @param userName
 * @return
 */
package com.yjx.note.dao;
import com.yjx.note.po.User;
public interface UserDao {
    //根据用户名字查询User用户
    User queryUserByName(String uname);
}

