# U-Boot from a shallow git clone, with the config fragments and default
# environment of the board (shared with Buildroot)

require recipes-bsp/u-boot/u-boot-common.inc
require recipes-bsp/u-boot/u-boot.inc

LIC_FILES_CHKSUM = "file://Licenses/README;md5=2ca5f2c35c8cc335f0a19756634782f1"

SRC_URI = "git://github.com/angeloc/u-boot.git;protocol=https;branch=${UBOOT_BRANCH} \
           ${@' '.join('file://' + f for f in (d.getVar('BOARD_UBOOT_FRAGMENTS') + ' ' + d.getVar('BOARD_UBOOT_ENV_FILE')).split())}"
BB_GIT_SHALLOW = "1"

FILESEXTRAPATHS:prepend := "${BOARDS_TOPDIR}:"

DEPENDS += "bc-native dtc-native gnutls-native openssl-native python3-pyelftools-native"
PROVIDES += "u-boot"

BOARD_UBOOT_FRAGMENTS ?= ""
BOARD_UBOOT_ENV_FILE ?= ""

do_configure:append() {
	for f in ${BOARD_UBOOT_FRAGMENTS}; do
		merge_config.sh -m -O ${B} ${B}/.config ${UNPACKDIR}/$f
	done
	if [ -n "${BOARD_UBOOT_ENV_FILE}" ]; then
		printf 'CONFIG_USE_DEFAULT_ENV_FILE=y\nCONFIG_DEFAULT_ENV_FILE="%s"\n' \
			"${UNPACKDIR}/${BOARD_UBOOT_ENV_FILE}" > ${B}/env.cfg
		merge_config.sh -m -O ${B} ${B}/.config ${B}/env.cfg
	fi
	oe_runmake -C ${S} O=${B} olddefconfig
}
