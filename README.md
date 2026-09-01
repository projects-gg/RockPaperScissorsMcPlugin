
![frame1-ezgif com-optimize](https://github.com/user-attachments/assets/4ea9db33-73fe-4d22-89c6-d94f742c68b5)
![frame2-ezgif com-optimize](https://github.com/user-attachments/assets/f7e0127a-21f0-45f2-9fbc-34ed9ccc37d0)



## What is Rock Paper Scissors?

RockPaperScissors is a Paper plugin that lets players challenge each other to currency-backed rock-paper-scissors duels.

## Requirements

- Paper 26.2 build 121 or newer
- Java 25
- Vault 1.7.x and a Vault-compatible economy plugin

This release targets Paper 26.2 directly and does not support Spigot.

## Features

- Currency bets through Vault
- Inventory-based game and player-selection menus
- Expiring player invitations
- Configurable messages, limits and GUI items

## Commands

- `/rps game <bet> [player]` - open the player menu or send a game invitation
- `/rps accept <player>` - accept a game invitation
- `/rps toggle` - toggle incoming invitations
- `/rpsreload` - reload configuration (`rps.admin.reload`)

## Build

```shell
mvn clean package
```

The distributable JAR is written to `target/RockPaperScissors-1.4.0.jar`.

## Support

[Open an issue](https://github.com/projects-gg/RockPaperScissorsMcPlugin/issues) or [join Discord](https://discord.com/invite/NfcnukNMmW).

Maintained by **rudde**. Originally created by **Rigoletto**.
