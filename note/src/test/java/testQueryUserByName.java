@Test
    public void testQueryUserByName() {
        SqlSession sqlSession = MybatisUtils.getSqlSession();
        UserDao userDao = sqlSession.getMapper(UserDao.class);
        User user = userDao.queryUserByName("admin");
        System.out.println(user.toString());
    }