package org.henrikjavayh.ws_lektion_4.controller;

import org.henrikjavayh.ws_lektion_4.model.CustomUser;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController //Contains @Responsebody @ Controller
//@Controller
//@Component
//@ResponseBody
@RequestMapping(value = "/v1/user")
public class UserController {
        //Debugging user list(db users)
    List<CustomUser> userList = new ArrayList<>(
            List.of(
                    new CustomUser(0,"tord", "123", true),
                    new CustomUser(1,"karl", "abc", true),
                    new CustomUser(2,"Anki", "987", true),
                    new CustomUser(3,"pytte", "oik", true)

            )
    );


    @GetMapping("/")
    public List<CustomUser> userList() {

        return userList;

        //Alternativt: @GetMapping("/Lars")
        //    public CustomUser getLars() {
        //        return new CustomUser(0, "Lars", "123", true);
        //    }
    }

    @DeleteMapping("/{username}")
    public CustomUser deleteUser(@PathVariable ("username") String username) {

        CustomUser customUserToDelete;

        for (int i = 0; i < userList.size(); i++) {
            if (Objects.equals(userList.get(i).username(), username)) {
                customUserToDelete = userList.get(i);
                userList().remove(customUserToDelete);

                return customUserToDelete;
            }

        }

        return null;
    }


}
