require u-boot-boards.inc

UBOOT_BRANCH = "industio-purple-pi-r1"
SRCREV = "2c3846fc650bd19fd993fdec4cb27b1c09f17ede"

# The vendor parts of the boot chain are in the U-Boot tree
do_deploy:append() {
	install -m 0644 ${S}/board/industio/purple-pi-r1/gcis.bin ${DEPLOYDIR}/gcis.bin
	install -m 0644 ${S}/board/industio/purple-pi-r1/ipl.bin ${DEPLOYDIR}/ipl.bin
}

COMPATIBLE_MACHINE = "purple-pi-r1"
