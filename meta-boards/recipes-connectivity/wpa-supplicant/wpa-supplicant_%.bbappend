# No network in the default configuration: drop the open one of oe-core
do_install:append() {
	sed -i '/^network={/,/^}/d' ${D}${sysconfdir}/wpa_supplicant.conf
}
