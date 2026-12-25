package io.github.edgarordonezz.skincarescanner.users;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UsersTest {
    @Test
    void emailIsTrimmedAndLowercased() {
        Users users = new Users(" Edgar@Test.com ", "hash123");

        assertEquals("edgar@test.com", users.getEmail());
    }
}
