SUMMARY = "Small console image, as the Buildroot defconfigs of the boards"
LICENSE = "MIT"

inherit core-image

IMAGE_INSTALL = "packagegroup-core-boot boards-init \
                 ${MACHINE_EXTRA_RDEPENDS} ${MACHINE_EXTRA_RRECOMMENDS} \
                 ${CORE_IMAGE_EXTRA_INSTALL}"
IMAGE_INSTALL:append:purple-pi-r1 = " boards-wifi iw"
IMAGE_LINGUAS = ""

# root logs in without a password, as in the Buildroot defconfigs
IMAGE_FEATURES += "allow-empty-password empty-root-password allow-root-login"

# rootfs.ubi, rootfs.wic: the names of Buildroot, used by the flash scripts
IMAGE_LINK_NAME = "rootfs"
