__int64 *__fastcall sub_46EF35CC8C60(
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
        void *a12,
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
      v54 = &unk_46EF43E2EDD2;
      a5 = &unk_46EF43E48352;
      a6 = sub_46EF4353B1D0;
      a7 = &unk_46EF43E2F7E8;
      a8 = &unk_46EF43E4A6A2;
      a9 = sub_46EF4353DA90;
      a10 = &unk_46EF43E2E227;
      a11 = &unk_46EF43E2E229;
      a12 = &unk_46EF4353DB90;
      a13 = &unk_46EF43E2F344;
      a14 = &unk_46EF43E2E238;
      a15 = sub_46EF4353DBA0;
      a16 = &unk_46EF43E2E2C0;
      a17 = &unk_46EF43E2E23E;
      a18 = sub_46EF4353EBC0;
      a19 = &unk_46EF43E2F340;
      a20 = &unk_46EF43E2E250;
      a21 = sub_46EF4353F650;
      a22 = &unk_46EF43E2E587;
      a23 = &unk_46EF43E2E270;
      a24 = sub_46EF4353FE30;
      a25 = &unk_46EF43E2E612;
      a26 = &unk_46EF43E2E270;
      a27 = sub_46EF435402B0;
      a28 = &unk_46EF43E2E56E;
      a29 = &unk_46EF43E2E2D0;
      a30 = sub_46EF43540690;
      a31 = &unk_46EF43E2E587;
      a32 = &unk_46EF43E2E2F0;
      a33 = sub_46EF435426A0;
      a34 = &unk_46EF43E2E612;
      a35 = &unk_46EF43E2E2F0;
      a36 = sub_46EF43542E20;
      a37 = &unk_46EF43E2F38B;
      a38 = &unk_46EF43E2E360;
      a39 = sub_46EF43543280;
      a40 = &unk_46EF43E2E2C0;
      a41 = &unk_46EF43E2E380;
      a42 = sub_46EF435467A0;
      a43 = &unk_46EF43E2E2C0;
      a44 = &unk_46EF43E2E420;
      a45 = sub_46EF435485F0;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E4C0;
      a48 = sub_46EF43548CA0;
      a49 = &unk_46EF43E4A6B0;
      a50 = &unk_46EF43E2E23E;
      a51 = sub_46EF43549E50;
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
