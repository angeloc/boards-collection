# Linux from a shallow git clone, configured with the linux.config of the
# board (shared with Buildroot) and the fragments of BOARD_KERNEL_FRAGMENTS

SUMMARY = "Linux kernel"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

inherit kernel

SRC_URI = "git://github.com/angeloc/linux.git;protocol=https;branch=${KBRANCH} \
           file://linux.config \
           ${@' '.join('file://' + f for f in d.getVar('BOARD_KERNEL_FRAGMENTS').split())}"
BB_GIT_SHALLOW = "1"
# kernel.bbclass points S at work-shared: start from the git checkout,
# do_symlink_kernsrc moves it there
S = "${UNPACKDIR}/${BP}"

BOARD_KERNEL_FRAGMENTS ?= ""

do_configure:prepend() {
	cp ${UNPACKDIR}/linux.config ${B}/.config
	for f in ${BOARD_KERNEL_FRAGMENTS}; do
		${S}/scripts/kconfig/merge_config.sh -m -O ${B} ${B}/.config ${UNPACKDIR}/$f
	done
}

# The modules do not bring the kernel image into the rootfs: the boards boot
# a FIT, or list kernel-image in the machine as the Pico Mini A does
RRECOMMENDS:${KERNEL_PACKAGE_NAME}-base = ""
