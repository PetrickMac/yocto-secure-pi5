SUMMARY = "Small test program for secure-pi5"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://hello-secure.c"
S = "${WORKDIR}"

do_compile() {
    ${CC} ${CFLAGS} ${LDFLAGS} hello-secure.c -o hello-secure
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 hello-secure ${D}${bindir}/
}
