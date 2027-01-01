# antichroma

antichroma is a legacy fabric mod which fixes an issue of old versions of Minecraft on ARM macOS: before Minecraft 1.6, the red and blue color channels of Minecraft are inverted in windowed mode, causing the game to be shown in an incorrect color state.

| Before | After |
|:------:|:-----:|
| ![Red and blue swapped](docs/before.png) | ![Correct colors](docs/after.png) |

Antichroma fixes the color issue by requesting the colors in a format which does not get misinterpreted by macOS (thanks jojoe).

Currently only for mc1.0-1.5.2.

made by zelario12 (rkflwr-andrew)