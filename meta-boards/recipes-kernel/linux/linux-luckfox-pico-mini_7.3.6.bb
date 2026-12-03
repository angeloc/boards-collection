require linux-boards.inc

KBRANCH = "luckfox-pico-mini"
SRCREV = "a619dc2d0dad2203ddbd01a453e687beae0eea7d"

FILESEXTRAPATHS:prepend := "${BOARDS_TOPDIR}/board/luckfox/pico-mini:"

COMPATIBLE_MACHINE = "luckfox-pico-mini-a|luckfox-pico-mini-b"
