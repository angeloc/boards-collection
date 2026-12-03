SUMMARY = "Kernel FIT image and flash script of the board"
DESCRIPTION = "Builds BOARD_FIT_NAME from the BOARD_FIT_ITS source and \
deploys it with BOARD_FLASH_SCRIPT, as the Buildroot post-image scripts do."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit deploy nopackages

FILESEXTRAPATHS:prepend := "${BOARDS_TOPDIR}:"
SRC_URI = "file://${BOARD_FIT_ITS} file://${BOARD_FLASH_SCRIPT}"
S = "${UNPACKDIR}"

DEPENDS = "u-boot-mkimage-native dtc-native"
do_compile[depends] += "virtual/kernel:do_deploy"

do_compile() {
	rm -rf ${B}/fit
	mkdir -p ${B}/fit
	cp ${UNPACKDIR}/${BOARD_FIT_ITS} ${B}/fit/image.its
	cp ${DEPLOY_DIR_IMAGE}/${KERNEL_IMAGETYPE} ${B}/fit/
	for dtb in ${KERNEL_DEVICETREE}; do
		cp ${DEPLOY_DIR_IMAGE}/$(basename $dtb) ${B}/fit/
	done
	cd ${B}/fit && mkimage -f image.its ${BOARD_FIT_NAME}
}

do_deploy() {
	install -m 0644 ${B}/fit/${BOARD_FIT_NAME} ${DEPLOYDIR}/
	install -m 0755 ${UNPACKDIR}/${BOARD_FLASH_SCRIPT} ${DEPLOYDIR}/
}
addtask deploy after do_compile

COMPATIBLE_MACHINE = "purple-pi-r1|luckfox-pico-mini-b"
PACKAGE_ARCH = "${MACHINE_ARCH}"
