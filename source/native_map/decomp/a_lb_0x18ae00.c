__int64 *__fastcall sub_46EF35C7AE00(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        void *a6,
        void *a7,
        void *a8,
        void *a9,
        void *a10,
        void *a11,
        void *a12,
        void *a13,
        void *a14,
        void *a15,
        void *a16,
        void *a17,
        void *a18,
        void *a19,
        void *a20,
        void *a21,
        void *a22,
        void *a23,
        void *a24,
        void *a25,
        void *a26,
        void *a27,
        void *a28,
        void *a29,
        void *a30,
        void *a31,
        void *a32,
        void *a33,
        void *a34,
        void *a35,
        void *a36,
        void *a37,
        void *a38,
        void *a39)
{
  __int64 *result; // rax
  __int64 v40; // rdx
  __int64 v41; // rsi
  void *v42; // [rsp+168h] [rbp+20h] BYREF

  result = a2;
  v40 = *a3;
  if ( *a3 != 0 )
  {
    v41 = *result;
    if ( *result != 0 )
    {
      v42 = &unk_46EF43E2E242;
      a5 = &unk_46EF43E2E564;
      a6 = &unk_46EF3BD80B70;
      a7 = &unk_46EF43E2E568;
      a8 = &unk_46EF43E340DF;
      a9 = &unk_46EF3BD80B80;
      a10 = &unk_46EF43E2E562;
      a11 = &unk_46EF43E2E23E;
      a12 = &unk_46EF3BD80B90;
      a13 = &unk_46EF43E2E227;
      a14 = &unk_46EF43E35C30;
      a15 = &unk_46EF3BD80BA0;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E35C40;
      a18 = &unk_46EF3BD80BB0;
      a19 = &unk_46EF43E2F33E;
      a20 = &unk_46EF43E35C60;
      a21 = &unk_46EF3BD80BC0;
      a22 = &unk_46EF43E2E8A2;
      a23 = &unk_46EF43E35C85;
      a24 = &unk_46EF3BD80BD0;
      a25 = &unk_46EF43E2E58F;
      a26 = &unk_46EF43E2E23E;
      a27 = &unk_46EF3BD80BE0;
      a28 = &unk_46EF43E2F10D;
      a29 = &unk_46EF43E340DF;
      a30 = &unk_46EF3BD80BF0;
      a31 = &unk_46EF43E2E717;
      a32 = &unk_46EF43E35C8F;
      a33 = &unk_46EF3BD80C00;
      a34 = &unk_46EF43E2F007;
      a35 = &unk_46EF43E35CA0;
      a36 = &unk_46EF3BD80C10;
      a37 = &unk_46EF43E2EDE8;
      a38 = &unk_46EF43E2E23E;
      a39 = &unk_46EF3BD80C20;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v41 + 1720LL))(
                            v41,
                            v40,
                            &v42,
                            12);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v41 + 1824LL))(v41);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v41 + 128LL))(v41);
      }
    }
  }
  return result;
}
