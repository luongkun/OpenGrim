__int64 *__fastcall sub_46EF35C82F60(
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
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)())
{
  __int64 *result; // rax
  __int64 v58; // rdx
  __int64 v59; // rsi
  void *v60; // [rsp+1F8h] [rbp+20h] BYREF

  result = a2;
  v58 = *a3;
  if ( *a3 != 0 )
  {
    v59 = *result;
    if ( *result != 0 )
    {
      v60 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF3E6672D0;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF3E667CC0;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF3E668760;
      a13 = &unk_46EF43E43B00;
      a14 = &unk_46EF43E43B03;
      a15 = sub_46EF3E669230;
      a16 = &unk_46EF43E43B0C;
      a17 = &unk_46EF43E43B0F;
      a18 = sub_46EF3E669330;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E238;
      a21 = sub_46EF3E669430;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E23E;
      a24 = sub_46EF3E66A450;
      a25 = &unk_46EF43E2E242;
      a26 = &unk_46EF43E2E250;
      a27 = sub_46EF3E66BF80;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E270;
      a30 = sub_46EF3E66C760;
      a31 = &unk_46EF43E2E242;
      a32 = &unk_46EF43E2E270;
      a33 = sub_46EF3E66CBE0;
      a34 = &unk_46EF43E2E2C0;
      a35 = &unk_46EF43E2E2D0;
      a36 = sub_46EF3E66CFC0;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E2F0;
      a39 = sub_46EF3E66EFD0;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E2E2F0;
      a42 = sub_46EF3E66F750;
      a43 = &unk_46EF43E2E354;
      a44 = &unk_46EF43E2E360;
      a45 = sub_46EF3E66FBB0;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E380;
      a48 = sub_46EF3E6730D0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E420;
      a51 = sub_46EF3E674EE0;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E4C0;
      a54 = sub_46EF3E675590;
      a55 = &unk_46EF43E43B20;
      a56 = &unk_46EF43E2E23E;
      a57 = sub_46EF3E676740;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v59 + 1720LL))(
                            v59,
                            v58,
                            &v60,
                            18);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v59 + 1824LL))(v59);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v59 + 128LL))(v59);
      }
    }
  }
  return result;
}
