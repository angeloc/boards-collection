SUMMARY = "Boot scripts of the boards, run by the busybox rcS"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

SRC_URI = "file://volatile \
           file://network"

S = "${UNPACKDIR}"

inherit allarch

do_install() {
	install -d ${D}${sysconfdir}/init.d ${D}${sysconfdir}/rcS.d
	install -m 0755 ${S}/volatile ${S}/network ${D}${sysconfdir}/init.d/
	# The busybox rcS starts /etc/rcS.d/S??* in order
	ln -s ../init.d/volatile ${D}${sysconfdir}/rcS.d/S01volatile
	ln -s ../init.d/mdev ${D}${sysconfdir}/rcS.d/S02mdev
	ln -s ../init.d/syslog ${D}${sysconfdir}/rcS.d/S03syslog
	ln -s ../init.d/network ${D}${sysconfdir}/rcS.d/S40network
}

RDEPENDS:${PN} = "busybox busybox-mdev busybox-syslog busybox-udhcpc"
