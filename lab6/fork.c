#include <stdio.h>
#include <unistd.h>

int main()
{
    printf("enter half of the number of times you want to print hello world\n");
    int n,i;
    scanf("%d",&n);
    for(i=0;i<n;i++)
    {
        fork();
    }
    printf("hello world\n");
    return 0;
}
