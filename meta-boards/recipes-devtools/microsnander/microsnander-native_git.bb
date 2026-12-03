SUMMARY = "SPI NOR/NAND programmer, also for the boot flash of SigmaStar boards"
HOMEPAGE = "https://github.com/OpenIPC/microsnander"
LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://LICENSE;md5=b234ee4d69f5fce4486a80fdaf4a4263"

SRC_URI = "git://github.com/OpenIPC/microsnander.git;protocol=https;branch=main \
           file://0001-SigmaStar-ISP-a-SPI-NAND-is-found-1.55.2.patch"
SRCREV = "d15a96fcf840f0644ac7945e6a3e759b4c208dd2"
BB_GIT_SHALLOW = "1"
PV = "0+git"

# The patch is shared with the Buildroot package
FILESEXTRAPATHS:prepend := "${BOARDS_TOPDIR}/package/microsnander:"

inherit native

INSANE_SKIP:${PN} += "already-stripped"

do_compile() {
	oe_runmake -C ${S}/src
}

do_install() {
	install -D -m 0755 ${S}/src/microsnander ${D}${bindir}/microsnander
}
