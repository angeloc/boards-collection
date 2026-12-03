SUMMARY = "Rockchip binaries: DDR init and the USB loader"
HOMEPAGE = "https://github.com/rockchip-linux/rkbin"
LICENSE = "Proprietary"
LIC_FILES_CHKSUM = "file://LICENSE;md5=11e3673115959bf596feaaa6ea7ce9a5"

SRC_URI = "git://github.com/rockchip-linux/rkbin.git;protocol=https;branch=master"
SRCREV = "f43a462e7a1429a9d407ae52b4745033034a6cf9"
BB_GIT_SHALLOW = "1"
PV = "0+git"

inherit deploy nopackages

# RKBIN_TPL: the DDR init, for U-Boot. RKBIN_USB_LOADER_INI: the boot
# merger file of the USB loader, packed with rkdeveloptool
RKBIN_USB_LOADER_INI ?= ""
DEPENDS += "${@'rkdeveloptool-native' if d.getVar('RKBIN_USB_LOADER_INI') else ''}"

# rkdeveloptool reads config.ini from the current directory, with the
# paths of the binaries relative to the rkbin repository
do_compile() {
	if [ -n "${RKBIN_USB_LOADER_INI}" ]; then
		rm -rf ${B}/usb-loader
		mkdir -p ${B}/usb-loader
		ln -s ${S}/bin ${B}/usb-loader/bin
		cp ${S}/${RKBIN_USB_LOADER_INI} ${B}/usb-loader/config.ini
		cd ${B}/usb-loader && rkdeveloptool pack
	fi
}

do_deploy() {
	install -m 0644 ${S}/${RKBIN_TPL} ${DEPLOYDIR}/
	if [ -n "${RKBIN_USB_LOADER_INI}" ]; then
		install -m 0644 ${B}/usb-loader/*.bin ${DEPLOYDIR}/
	fi
}
addtask deploy after do_compile

COMPATIBLE_MACHINE = "luckfox-pico-mini-a|luckfox-pico-mini-b"
PACKAGE_ARCH = "${MACHINE_ARCH}"
