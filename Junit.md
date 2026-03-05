assertEquals(expected, actual);
assertNotEquals(unexpected, actual);

assertTrue(condition);
assertFalse(condition);

assertNull(object);
assertNotNull(object);


assertNull(object);
assertNotNull(object);


assert Arrays.equals(nums, expectedArray);

Exception ex = assertThrows(
IllegalArgumentException.class,
() -> service.transfer(-10)
);

assertEquals("Amount must be positive", ex.getMessage());


-----


Mockito 

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository repository;

    @InjectMocks
    UserService service;

}
when(repository.findById(1L))
.thenReturn(Optional.of(user));

when(repository.save(any()))
.thenThrow(new RuntimeException("DB error"));


Verify Interactions (VERY IMPORTANT)
verify(repository, times(1)).save(user);
verify(repository, never()).delete(any());
verify(repository, atLeastOnce()).save(any());


