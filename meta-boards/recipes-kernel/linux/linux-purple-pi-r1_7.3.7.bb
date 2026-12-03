require linux-boards.inc

KBRANCH = "industio-purple-pi-r1"
SRCREV = "51a3cef0e2dbc1e4e9b70bb062381f09055f2260"

FILESEXTRAPATHS:prepend := "${BOARDS_TOPDIR}/board/industio/purple-pi-r1:${THISDIR}/files/purple-pi-r1:"
BOARD_KERNEL_FRAGMENTS = "fixups.cfg"

COMPATIBLE_MACHINE = "purple-pi-r1"
