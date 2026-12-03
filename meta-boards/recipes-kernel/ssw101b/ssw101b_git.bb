SUMMARY = "Driver and firmware of the SigmaStar SSW101B USB Wi-Fi chip"
HOMEPAGE = "https://github.com/angeloc/ssw101b"
LICENSE = "GPL-2.0-only & Proprietary"
LICENSE:${PN}-firmware = "Proprietary"
LIC_FILES_CHKSUM = "file://COPYING;md5=570a9b3749dd0463a1778803b12a6dce \
                    file://firmware/README.md;md5=3e5830b138e5715e13ebbb8e3263a473"

SRC_URI = "git://github.com/angeloc/ssw101b.git;protocol=https;branch=main"
SRCREV = "89fa64c4e5e9b9446a973f0fe3c429e9ebd7af0b"
BB_GIT_SHALLOW = "1"
PV = "0+git"

inherit module

# The Makefile is for kbuild only
EXTRA_OEMAKE += "-C ${STAGING_KERNEL_DIR} M=${S}"
MODULES_INSTALL_TARGET = "modules_install"

do_install:append() {
	install -D -m 0644 ${S}/firmware/ssw101b-usb.bin \
		${D}${nonarch_base_libdir}/firmware/ssw101b/ssw101b-usb.bin
}

PACKAGES += "${PN}-firmware"
FILES:${PN}-firmware = "${nonarch_base_libdir}/firmware/ssw101b"
RRECOMMENDS:${PN} += "${PN}-firmware"

COMPATIBLE_MACHINE = "purple-pi-r1"
