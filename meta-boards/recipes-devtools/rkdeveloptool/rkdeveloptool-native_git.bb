SUMMARY = "Flash Rockchip boards over USB in maskrom mode"
HOMEPAGE = "https://github.com/rockchip-linux/rkdeveloptool"
LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://license.txt;md5=ea9445d9cc03d508cf6bb769d15a54ef"

SRC_URI = "git://github.com/rockchip-linux/rkdeveloptool.git;protocol=https;branch=master \
           file://0001-pack-support-the-RC4_OFF-flag.patch \
           file://0002-pack-fix-the-parsing-of-the-loader-names.patch \
           file://0003-pack-skip-the-unsupported-keys-of-the-OUTPUT-section.patch"
SRCREV = "304f073752fd25c854e1bcf05d8e7f925b1f4e14"
BB_GIT_SHALLOW = "1"
PV = "0+git"

# The patches are shared with the Buildroot package
FILESEXTRAPATHS:prepend := "${BOARDS_TOPDIR}/package/rockchip-rkdeveloptool:"

DEPENDS = "libusb1-native"

inherit autotools pkgconfig native
