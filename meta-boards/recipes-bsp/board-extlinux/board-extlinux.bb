SUMMARY = "extlinux.conf of the board, read by U-Boot"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

FILESEXTRAPATHS:prepend := "${BOARDS_TOPDIR}:"
SRC_URI = "file://${BOARD_EXTLINUX_CONF}"
S = "${UNPACKDIR}"

do_install() {
	install -D -m 0644 ${UNPACKDIR}/${BOARD_EXTLINUX_CONF} ${D}/boot/extlinux/extlinux.conf
}

FILES:${PN} = "/boot/extlinux"

COMPATIBLE_MACHINE = "luckfox-pico-mini-a"
PACKAGE_ARCH = "${MACHINE_ARCH}"
