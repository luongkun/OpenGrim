__int64 *__fastcall sub_46EF35C235D0(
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
        void *a21,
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
      a5 = &unk_46EF43E2EFF2;
      a6 = sub_46EF40A0EBB0;
      a7 = &unk_46EF43E2F33C;
      a8 = &unk_46EF43E37D02;
      a9 = sub_46EF40A188C0;
      a10 = &unk_46EF43E2E587;
      a11 = &unk_46EF43E37D02;
      a12 = sub_46EF40A18C80;
      a13 = &unk_46EF43E2F10D;
      a14 = &unk_46EF43E37D11;
      a15 = sub_46EF40A19040;
      a16 = &unk_46EF43E2EF7E;
      a17 = &unk_46EF43E2EF90;
      a18 = sub_46EF40A1A640;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E229;
      a21 = &unk_46EF40A1E250;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E238;
      a24 = sub_46EF40A1E260;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E23E;
      a27 = sub_46EF40A1F280;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E270;
      a30 = sub_46EF40A24F00;
      a31 = &unk_46EF43E2E2C0;
      a32 = &unk_46EF43E2E2D0;
      a33 = sub_46EF40A25380;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E2F0;
      a36 = sub_46EF40A27390;
      a37 = &unk_46EF43E2E354;
      a38 = &unk_46EF43E2E360;
      a39 = sub_46EF40A27B10;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E380;
      a42 = sub_46EF40A2B030;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E420;
      a45 = sub_46EF40A2CE70;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E4C0;
      a48 = sub_46EF40A2D520;
      a49 = &unk_46EF43E37D20;
      a50 = &unk_46EF43E2E23E;
      a51 = sub_46EF40A2E6D0;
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
