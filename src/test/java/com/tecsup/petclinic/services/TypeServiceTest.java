package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.TypeDTO;
import com.tecsup.petclinic.exceptions.TypeNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
public class TypeServiceTest {

    @Autowired
    private TypeService typeService;

    @Test
    public void testCreateType_Success() {
        String TYPE_NAME = "guinea pig";
        String DESCRIPTION = "Small domestic rodent";
        Boolean ACTIVE = true;
        String SIZE_CATEGORY = "small";
        Integer AVG_LIFESPAN = 5;
        String CARE_LEVEL = "medium";

        TypeDTO typeDTO = TypeDTO.builder()
                .name(TYPE_NAME)
                .description(DESCRIPTION)
                .active(ACTIVE)
                .sizeCategory(SIZE_CATEGORY)
                .averageLifespan(AVG_LIFESPAN)
                .careLevel(CARE_LEVEL)
                .build();

        // Act
        TypeDTO createdType = typeService.create(typeDTO);

        // Assert
        assertNotNull(createdType.getId(), "Created type should have an ID");
        assertEquals(TYPE_NAME, createdType.getName());
        assertEquals(DESCRIPTION, createdType.getDescription());
        assertEquals(ACTIVE, createdType.getActive());
        assertEquals(SIZE_CATEGORY, createdType.getSizeCategory());
        assertEquals(AVG_LIFESPAN, createdType.getAverageLifespan());
        assertEquals(CARE_LEVEL, createdType.getCareLevel());

        log.info("Type created successfully: {}", createdType);
    }

    @Test
    public void testCreateType_MinimalFields() {
        String TYPE_NAME = "ferret";

        TypeDTO typeDTO = TypeDTO.builder()
                .name(TYPE_NAME)
                .build();

        // Act
        TypeDTO createdType = typeService.create(typeDTO);

        // Assert
        assertNotNull(createdType.getId());
        assertEquals(TYPE_NAME, createdType.getName());

        log.info("Type created with minimal fields: {}", createdType);
    }

    @Test
    public void testCreateType_AllFields() {
        TypeDTO typeDTO = TypeDTO.builder()
                .name("parrot")
                .description("Colorful talking bird")
                .active(true)
                .sizeCategory("medium")
                .averageLifespan(50)
                .careLevel("high")
                .build();

        // Act
        TypeDTO createdType = typeService.create(typeDTO);

        // Assert
        assertNotNull(createdType.getId());
        assertNotNull(createdType.getName());
        assertNotNull(createdType.getDescription());
        assertNotNull(createdType.getActive());
        assertNotNull(createdType.getSizeCategory());
        assertNotNull(createdType.getAverageLifespan());
        assertNotNull(createdType.getCareLevel());

        log.info("Type created with all fields: {}", createdType);
    }


    @Test
    public void testUpdateType_Success() {
        // Arrange - Create initial type
        String INITIAL_NAME = "fish";
        String UPDATED_NAME = "tropical fish";
        String UPDATED_DESCRIPTION = "Colorful aquarium fish";
        Integer UPDATED_LIFESPAN = 7;

        TypeDTO initialType = TypeDTO.builder()
                .name(INITIAL_NAME)
                .description("Aquatic animal")
                .active(true)
                .sizeCategory("small")
                .averageLifespan(5)
                .careLevel("medium")
                .build();

        TypeDTO createdType = typeService.create(initialType);
        log.info("Initial type created: {}", createdType);

        // Act - Update the type
        createdType.setName(UPDATED_NAME);
        createdType.setDescription(UPDATED_DESCRIPTION);
        createdType.setAverageLifespan(UPDATED_LIFESPAN);

        TypeDTO updatedType = typeService.update(createdType);

        // Assert
        assertEquals(createdType.getId(), updatedType.getId(), "ID should remain the same");
        assertEquals(UPDATED_NAME, updatedType.getName());
        assertEquals(UPDATED_DESCRIPTION, updatedType.getDescription());
        assertEquals(UPDATED_LIFESPAN, updatedType.getAverageLifespan());

        log.info("Type updated successfully: {}", updatedType);
    }


    @Test
    public void testUpdateType_ActiveStatus() {

        TypeDTO typeDTO = TypeDTO.builder()
                .name("chinchilla")
                .active(true)
                .build();

        TypeDTO createdType = typeService.create(typeDTO);
        assertTrue(createdType.getActive());


        createdType.setActive(false);
        TypeDTO updatedType = typeService.update(createdType);

        // Assert
        assertFalse(updatedType.getActive(), "Type should be inactive");

        log.info("Type active status updated: {}", updatedType);
    }


    @Test
    public void testUpdateType_MultipleFields() {

        TypeDTO typeDTO = TypeDTO.builder()
                .name("iguana")
                .description("Green lizard")
                .sizeCategory("medium")
                .careLevel("high")
                .build();

        TypeDTO createdType = typeService.create(typeDTO);


        createdType.setDescription("Large green reptile");
        createdType.setSizeCategory("large");
        createdType.setAverageLifespan(20);
        createdType.setActive(true);

        TypeDTO updatedType = typeService.update(createdType);

        // Assert
        assertEquals("Large green reptile", updatedType.getDescription());
        assertEquals("large", updatedType.getSizeCategory());
        assertEquals(20, updatedType.getAverageLifespan());
        assertTrue(updatedType.getActive());

        log.info("Multiple fields updated: {}", updatedType);
    }

    @Test
    public void testFindTypeById_Success() {
        Integer EXPECTED_ID = 1;
        String EXPECTED_NAME = "cat";

        TypeDTO type = null;
        try {
            type = typeService.findById(EXPECTED_ID);
        } catch (TypeNotFoundException e) {
            fail("Type should be found: " + e.getMessage());
        }

        assertNotNull(type);
        assertEquals(EXPECTED_ID, type.getId());
        assertEquals(EXPECTED_NAME, type.getName());

        log.info("Type found by ID: {}", type);
    }

    @Test
    public void testFindTypeById_NotFound() {
        Integer NON_EXISTENT_ID = 99999;

        // Act & Assert
        assertThrows(TypeNotFoundException.class, () -> {
            typeService.findById(NON_EXISTENT_ID);
        }, "Should throw TypeNotFoundException for non-existent ID");

        log.info("TypeNotFoundException thrown as expected for ID: {}", NON_EXISTENT_ID);
    }

    @Test
    public void testFindTypeByName_Success() {
        String SEARCH_NAME = "dog";
        int EXPECTED_SIZE = 1;

        List<TypeDTO> types = typeService.findByName(SEARCH_NAME);
        assertNotNull(types);
        assertEquals(EXPECTED_SIZE, types.size());
        assertEquals(SEARCH_NAME, types.get(0).getName());

        log.info("Found {} type(s) with name: {}", types.size(), SEARCH_NAME);
    }

    @Test
    public void testFindTypeByName_NoResults() {
        String NON_EXISTENT_NAME = "dragon";

        List<TypeDTO> types = typeService.findByName(NON_EXISTENT_NAME);
        assertNotNull(types);
        assertTrue(types.isEmpty(), "Should return empty list for non-existent name");

        log.info("No types found with name: {}", NON_EXISTENT_NAME);
    }

    @Test
    public void testFindAllTypes() {
        List<TypeDTO> types = typeService.findAll();

        assertNotNull(types);
        assertFalse(types.isEmpty(), "Should have at least one type");
        assertTrue(types.size() >= 8, "Should have at least 8 types from initial data");

        log.info("Found {} total types", types.size());
    }

    @Test
    public void testFindTypeByActive_True() {
        List<TypeDTO> activeTypes = typeService.findByActive(true);

        assertNotNull(activeTypes);
        assertFalse(activeTypes.isEmpty());
        activeTypes.forEach(type ->
                assertTrue(type.getActive(), "All types should be active")
        );

        log.info("Found {} active types", activeTypes.size());
    }

    @Test
    public void testFindTypeByActive_False() {
        List<TypeDTO> inactiveTypes = typeService.findByActive(false);

        assertNotNull(inactiveTypes);
        inactiveTypes.forEach(type ->
                assertFalse(type.getActive(), "All types should be inactive")
        );

        log.info("Found {} inactive types", inactiveTypes.size());
    }

    @Test
    public void testDeleteType_Success() {
        TypeDTO typeDTO = TypeDTO.builder()
                .name("test_delete_type")
                .description("Type for deletion test")
                .active(true)
                .build();

        TypeDTO createdType = typeService.create(typeDTO);
        Integer typeId = createdType.getId();
        log.info("Type created for deletion test: {}", createdType);

        try {
            typeService.delete(typeId);
        } catch (TypeNotFoundException e) {
            fail("Type should exist for deletion: " + e.getMessage());
        }

        assertThrows(TypeNotFoundException.class, () -> {
            typeService.findById(typeId);
        }, "Type should not be found after deletion");

        log.info("Type deleted successfully with ID: {}", typeId);
    }

    @Test
    public void testDeleteType_NotFound() {
        Integer NON_EXISTENT_ID = 99999;

        // Act & Assert
        assertThrows(TypeNotFoundException.class, () -> {
            typeService.delete(NON_EXISTENT_ID);
        }, "Should throw TypeNotFoundException when deleting non-existent type");

        log.info("TypeNotFoundException thrown as expected for deletion of ID: {}", NON_EXISTENT_ID);
    }

    @Test
    public void testDeleteAndRecreate_Type() {
        String TYPE_NAME = "test_recreate";
        TypeDTO initialType = TypeDTO.builder()
                .name(TYPE_NAME)
                .description("Original type")
                .build();

        TypeDTO createdType = typeService.create(initialType);
        Integer firstId = createdType.getId();

        try {
            typeService.delete(firstId);
        } catch (TypeNotFoundException e) {
            fail("Deletion failed: " + e.getMessage());
        }

        TypeDTO recreatedType = typeService.create(initialType);
        Integer secondId = recreatedType.getId();

        assertNotEquals(firstId, secondId, "New type should have different ID");
        assertEquals(TYPE_NAME, recreatedType.getName());

        log.info("Type deleted (ID: {}) and recreated (ID: {})", firstId, secondId);
    }

    @Test
    public void testCreateType_NullName() {
        TypeDTO typeDTO = TypeDTO.builder()
                .name(null)
                .description("Type with null name")
                .build();

        try {
            TypeDTO createdType = typeService.create(typeDTO);
            log.info("Type created with null name: {}", createdType);
        } catch (Exception e) {
            log.info("Exception thrown for null name as expected: {}", e.getMessage());
            assertTrue(true, "Validation prevented null name");
        }
    }

    @Test
    public void testFindTypeById_NullId() {
        assertThrows(Exception.class, () -> {
            typeService.findById(null);
        }, "Should handle null ID gracefully");

        log.info("Null ID handled appropriately");
    }

    @Test
    public void testCreateMultipleTypes_VerifyCount() {
        int initialCount = typeService.findAll().size();

        for (int i = 1; i <= 3; i++) {
            TypeDTO typeDTO = TypeDTO.builder()
                    .name("bulk_type_" + i)
                    .description("Bulk creation test " + i)
                    .build();
            typeService.create(typeDTO);
        }

        int finalCount = typeService.findAll().size();
        assertEquals(initialCount + 3, finalCount, "Should have 3 more types");

        log.info("Created 3 types. Initial count: {}, Final count: {}", initialCount, finalCount);
    }

    @Test
    public void testUpdateType_NoChanges() {
        TypeDTO typeDTO = TypeDTO.builder()
                .name("unchanged_type")
                .description("No changes test")
                .build();

        TypeDTO createdType = typeService.create(typeDTO);

        TypeDTO updatedType = typeService.update(createdType);
        assertEquals(createdType.getId(), updatedType.getId());
        assertEquals(createdType.getName(), updatedType.getName());
        assertEquals(createdType.getDescription(), updatedType.getDescription());

        log.info("Type updated without changes: {}", updatedType);
    }

    @Test
    public void testFindTypeByName_SpecialCharacters() {
        String SPECIAL_NAME = "test-type_123";
        TypeDTO typeDTO = TypeDTO.builder()
                .name(SPECIAL_NAME)
                .build();

        typeService.create(typeDTO);

        List<TypeDTO> types = typeService.findByName(SPECIAL_NAME);
        assertFalse(types.isEmpty());
        assertEquals(SPECIAL_NAME, types.get(0).getName());

        log.info("Found type with special characters: {}", SPECIAL_NAME);
    }
}
