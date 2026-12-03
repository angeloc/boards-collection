require u-boot-boards.inc

UBOOT_BRANCH = "luckfox-pico-mini"
SRCREV = "439f93065967456d0e0f8863738595ad387f620e"

# binman puts the DDR init of rkbin in the idbloader
EXTRA_OEMAKE += "ROCKCHIP_TPL=${DEPLOY_DIR_IMAGE}/${@os.path.basename(d.getVar('RKBIN_TPL'))}"
do_compile[depends] += "rockchip-rkbin:do_deploy"

COMPATIBLE_MACHINE = "luckfox-pico-mini-a|luckfox-pico-mini-b"
