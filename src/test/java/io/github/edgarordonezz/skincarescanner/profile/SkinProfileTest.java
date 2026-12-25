package io.github.edgarordonezz.skincarescanner.profile;

import io.github.edgarordonezz.skincarescanner.users.Users;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SkinProfileTest {
    @Test
    void constructorSetsFields() {
        Users user = new Users("edgar@test.com", "hash123");

        SkinProfile profile = new SkinProfile(user, SkinType.OILY, "acne");

        assertEquals(user, profile.getUser());
        assertEquals(SkinType.OILY, profile.getSkinType());
        assertEquals("acne", profile.getConcerns());
    }
}
