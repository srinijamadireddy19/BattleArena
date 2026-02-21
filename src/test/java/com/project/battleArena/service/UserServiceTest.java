package com.project.battleArena.service;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    
    @Mock 
    privateUsersRepository usersRepository;

    @InjectMocks
    private UsersService usersService;

    @Mock
    private PasswordEncoder passwordEncoder;

    

    @Test 
    public void registerUserTest_whenUserGivesValidDetails_UserShouldBeRegisteredSuccessfully() {

        
    }


}
