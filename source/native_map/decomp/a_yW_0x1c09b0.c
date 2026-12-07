__int64 *__fastcall sub_46EF35CB09B0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)())
{
  __int64 *result; // rax
  __int64 v52; // rdx
  __int64 v53; // rsi
  void *v54; // [rsp+1C8h] [rbp+20h] BYREF

  result = a2;
  v52 = *a3;
  if ( *a3 != 0 )
  {
    v53 = *result;
    if ( *result != 0 )
    {
      v54 = &unk_46EF43E2F3A1;
      a5 = &unk_46EF43E48120;
      a6 = sub_46EF430401B0;
      a7 = &unk_46EF43E2F33E;
      a8 = &unk_46EF43E48160;
      a9 = sub_46EF43040FC0;
      a10 = &unk_46EF43E2E781;
      a11 = &unk_46EF43E48120;
      a12 = sub_46EF43041C10;
      a13 = &unk_46EF43E2E2C0;
      a14 = &unk_46EF43E48120;
      a15 = sub_46EF430429C0;
      a16 = &unk_46EF43E2E1FF;
      a17 = &unk_46EF43E32782;
      a18 = sub_46EF43043770;
      a19 = &unk_46EF43E2F2B4;
      a20 = &unk_46EF43E48191;
      a21 = sub_46EF43043950;
      a22 = &unk_46EF43E2E2C0;
      a23 = &unk_46EF43E4819B;
      a24 = sub_46EF43043BF0;
      a25 = &unk_46EF43E2EF48;
      a26 = &unk_46EF43E2EF60;
      a27 = sub_46EF43043E20;
      a28 = &unk_46EF43E2EF75;
      a29 = &unk_46EF43E2E713;
      a30 = sub_46EF43044860;
      a31 = &unk_46EF43E2EF7E;
      a32 = &unk_46EF43E2EF90;
      a33 = sub_46EF43045380;
      a34 = &unk_46EF43E481A6;
      a35 = &unk_46EF43E36631;
      a36 = sub_46EF43045F00;
      a37 = &unk_46EF43E481A9;
      a38 = &unk_46EF43E481B0;
      a39 = sub_46EF43046000;
      a40 = &unk_46EF43E481D4;
      a41 = &unk_46EF43E481E0;
      a42 = sub_46EF43046100;
      a43 = &unk_46EF43E48210;
      a44 = &unk_46EF43E48227;
      a45 = sub_46EF43046200;
      a46 = &unk_46EF43E48240;
      a47 = &unk_46EF43E48227;
      a48 = sub_46EF430462B0;
      a49 = &unk_46EF43E48254;
      a50 = &unk_46EF43E48227;
      a51 = sub_46EF43046360;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v53 + 1720LL))(
                            v53,
                            v52,
                            &v54,
                            16);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v53 + 1824LL))(v53);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v53 + 128LL))(v53);
      }
    }
  }
  return result;
}
