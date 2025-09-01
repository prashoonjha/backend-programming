package com.example.friends.controller;

import com.example.friends.domain.Friend;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class FriendController {

  private List<Friend> friends = new ArrayList<>();

  public FriendController() {
    friends.add(new Friend("Minna", "Pellikka"));
    friends.add(new Friend("Tanja", "Bergius"));
    friends.add(new Friend("Jukka", "Juslin"));
  }

  @GetMapping("/")
  public String showFriends(Model model) {
    model.addAttribute("friends", friends);
    return "friends";
  }

  @GetMapping("/add")
  public String addFriendForm(Model model) {
    model.addAttribute("friend", new Friend());
    return "add";
  }

  @PostMapping("/save")
  public String saveFriend(@ModelAttribute Friend friend) {
    friends.add(friend);
    return "redirect:/";
  }
}
