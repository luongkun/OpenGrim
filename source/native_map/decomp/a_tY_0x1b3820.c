__int64 *__fastcall sub_46EF35CA3820(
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
      v54 = &unk_46EF43E2E711;
      a5 = &unk_46EF43E46EC0;
      a6 = sub_46EF40A5DB10;
      a7 = &unk_46EF43E2E56E;
      a8 = &unk_46EF43E46ED9;
      a9 = sub_46EF40A5DDA0;
      a10 = &unk_46EF43E45612;
      a11 = &unk_46EF43E2E564;
      a12 = sub_46EF40A5DF80;
      a13 = &unk_46EF43E2E8F7;
      a14 = &unk_46EF43E2E564;
      a15 = sub_46EF40A5E070;
      a16 = &unk_46EF43E2EDD2;
      a17 = &unk_46EF43E2E564;
      a18 = sub_46EF40A5E160;
      a19 = &unk_46EF43E2EF48;
      a20 = &unk_46EF43E2EF60;
      a21 = sub_46EF40A5E260;
      a22 = &unk_46EF43E2EF75;
      a23 = &unk_46EF43E2E713;
      a24 = sub_46EF40A5F020;
      a25 = &unk_46EF43E2EF7E;
      a26 = &unk_46EF43E2EF90;
      a27 = sub_46EF40A5FE80;
      a28 = &unk_46EF43E46EE4;
      a29 = &unk_46EF43E33640;
      a30 = sub_46EF40A60CC0;
      a31 = &unk_46EF43E46EE7;
      a32 = &unk_46EF43E2E713;
      a33 = sub_46EF40A60DC0;
      a34 = &unk_46EF43E46EEA;
      a35 = &unk_46EF43E46EED;
      a36 = sub_46EF40A60EC0;
      a37 = &unk_46EF43E46EF6;
      a38 = &unk_46EF43E2E713;
      a39 = sub_46EF40A60FC0;
      a40 = &unk_46EF43E46EF9;
      a41 = &unk_46EF43E2E564;
      a42 = sub_46EF40A610C0;
      a43 = &unk_46EF43E46EFC;
      a44 = &unk_46EF43E31372;
      a45 = sub_46EF40A611C0;
      a46 = &unk_46EF43E46EFF;
      a47 = &unk_46EF43E31DB0;
      a48 = sub_46EF40A612C0;
      a49 = &unk_46EF43E46F10;
      a50 = &unk_46EF43E2E23E;
      a51 = sub_46EF40A613C0;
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
