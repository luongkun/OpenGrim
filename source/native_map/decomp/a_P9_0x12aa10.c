__int64 *__fastcall sub_46EF35C1AA10(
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
        void *a15,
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
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)())
{
  __int64 *result; // rax
  __int64 v55; // rdx
  __int64 v56; // rsi
  void *v57; // [rsp+1E8h] [rbp+20h] BYREF

  result = a2;
  v55 = *a3;
  if ( *a3 != 0 )
  {
    v56 = *result;
    if ( *result != 0 )
    {
      v57 = &unk_46EF43E2F33E;
      a5 = &unk_46EF43E33A60;
      a6 = sub_46EF3EA5CA90;
      a7 = &unk_46EF43E2E227;
      a8 = &unk_46EF43E33A80;
      a9 = sub_46EF3EA5CB70;
      a10 = &unk_46EF43E36AF0;
      a11 = &unk_46EF43E36B10;
      a12 = sub_46EF3EA5EFB0;
      a13 = &unk_46EF43E2E227;
      a14 = &unk_46EF43E2E229;
      a15 = &unk_46EF3EA5F0A0;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2E238;
      a18 = sub_46EF3EA5F0B0;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E23E;
      a21 = sub_46EF3EA600D0;
      a22 = &unk_46EF43E2E242;
      a23 = &unk_46EF43E2E250;
      a24 = sub_46EF3EA60D00;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E270;
      a27 = sub_46EF3EA614E0;
      a28 = &unk_46EF43E2E242;
      a29 = &unk_46EF43E2E270;
      a30 = sub_46EF3EA61960;
      a31 = &unk_46EF43E2E2C0;
      a32 = &unk_46EF43E2E2D0;
      a33 = sub_46EF3EA61D40;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E2F0;
      a36 = sub_46EF3EA63D50;
      a37 = &unk_46EF43E2E242;
      a38 = &unk_46EF43E2E2F0;
      a39 = sub_46EF3EA644D0;
      a40 = &unk_46EF43E2E354;
      a41 = &unk_46EF43E2E360;
      a42 = sub_46EF3EA64930;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E380;
      a45 = sub_46EF3EA67E50;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E420;
      a48 = sub_46EF3EA69CA0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E4C0;
      a51 = sub_46EF3EA6A350;
      a52 = &unk_46EF43E36B40;
      a53 = &unk_46EF43E2E23E;
      a54 = sub_46EF3EA6B500;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v56 + 1720LL))(
                            v56,
                            v55,
                            &v57,
                            17);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v56 + 1824LL))(v56);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v56 + 128LL))(v56);
      }
    }
  }
  return result;
}
