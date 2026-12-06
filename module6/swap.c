#include <stdio.h>

void swap(int *a, int *b)
{
    int temp = *a;
    *a = *b;
    *b = temp;
}

/* broken_swap does NOT work. It receives copies of the values, not their
   addresses. It swaps its own local copies, so the variables in main
   stay exactly the same. */
void broken_swap(int a, int b)
{
    int temp = a;
    a = b;
    b = temp;
}

int main()
{
    int x = 10;
    int y = 20;

    printf("Before swap: x = %d, y = %d\n", x, y);
    swap(&x, &y);
    printf("After swap:  x = %d, y = %d\n", x, y);

    printf("\n");

    int p = 10;
    int q = 20;

    printf("Before broken_swap: p = %d, q = %d\n", p, q);
    broken_swap(p, q);
    printf("After broken_swap:  p = %d, q = %d\n", p, q);

    return 0;
}
