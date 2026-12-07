__int64 *__fastcall sub_46EF35C74D60(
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
      v57 = &unk_46EF43E2E8D8;
      a5 = &unk_46EF43E41F32;
      a6 = sub_46EF3B95BB00;
      a7 = &unk_46EF43E2E8D8;
      a8 = &unk_46EF43E2FA20;
      a9 = sub_46EF3B95BB70;
      a10 = &unk_46EF43E2E64C;
      a11 = &unk_46EF43E2FA20;
      a12 = sub_46EF3B95CB00;
      a13 = &unk_46EF43E2E227;
      a14 = &unk_46EF43E2F8D0;
      a15 = &unk_46EF3B95CE20;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2E591;
      a18 = sub_46EF3B95CE30;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E597;
      a21 = sub_46EF3B95F270;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E5A0;
      a24 = sub_46EF3B95F370;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E4C0;
      a27 = sub_46EF3B95FF70;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E238;
      a30 = sub_46EF3B9611E0;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E23E;
      a33 = sub_46EF3B9620A0;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E270;
      a36 = sub_46EF3B964120;
      a37 = &unk_46EF43E2E2C0;
      a38 = &unk_46EF43E2E2D0;
      a39 = sub_46EF3B9645A0;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E2F0;
      a42 = sub_46EF3B966580;
      a43 = &unk_46EF43E2E354;
      a44 = &unk_46EF43E2E360;
      a45 = sub_46EF3B966D00;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E380;
      a48 = sub_46EF3B96A220;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E420;
      a51 = sub_46EF3B96C040;
      a52 = &unk_46EF43E41F40;
      a53 = &unk_46EF43E2E23E;
      a54 = sub_46EF3B96C6C0;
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
