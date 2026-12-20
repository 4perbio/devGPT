package com.aperbio.discord.bots;

import com.aperbio.discord.bots.internals.BotEngine;

public class App {
  public static void main(String[] args) {
    BotEngine botEngine = new BotEngine();
    botEngine.startBot();
  }
}
