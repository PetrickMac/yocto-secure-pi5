#include <stdio.h>
#include <unistd.h>

int main(void)
{
    printf("Hello from secure-pi5! Running as uid %d\n", (int)getuid());
    return 0;
}
