__int64 *__fastcall sub_46EF35C80EE0(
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
        __int64 (__fastcall *a48)())
{
  __int64 *result; // rax
  __int64 v49; // rdx
  __int64 v50; // rsi
  void *v51; // [rsp+1B8h] [rbp+20h] BYREF

  result = a2;
  v49 = *a3;
  if ( *a3 != 0 )
  {
    v50 = *result;
    if ( *result != 0 )
    {
      v51 = &unk_46EF43E2E354;
      a5 = &unk_46EF43E43620;
      a6 = sub_46EF3E73B110;
      a7 = &unk_46EF43E2F342;
      a8 = &unk_46EF43E2E23E;
      a9 = sub_46EF3E73C040;
      a10 = &unk_46EF43E2E227;
      a11 = &unk_46EF43E2E238;
      a12 = sub_46EF3E73CAC0;
      a13 = &unk_46EF43E2E227;
      a14 = &unk_46EF43E2E23E;
      a15 = sub_46EF3E73D980;
      a16 = &unk_46EF43E2E242;
      a17 = &unk_46EF43E2E250;
      a18 = sub_46EF3E73E950;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E270;
      a21 = sub_46EF3E73F130;
      a22 = &unk_46EF43E2E242;
      a23 = &unk_46EF43E2E270;
      a24 = sub_46EF3E73F5B0;
      a25 = &unk_46EF43E2E2C0;
      a26 = &unk_46EF43E2E2D0;
      a27 = sub_46EF3E73F990;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E2F0;
      a30 = sub_46EF3E7419A0;
      a31 = &unk_46EF43E2E242;
      a32 = &unk_46EF43E2E2F0;
      a33 = sub_46EF3E742120;
      a34 = &unk_46EF43E2E354;
      a35 = &unk_46EF43E2E360;
      a36 = sub_46EF3E742580;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E380;
      a39 = sub_46EF3E745AA0;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E420;
      a42 = sub_46EF3E7478C0;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E4C0;
      a45 = sub_46EF3E747F70;
      a46 = &unk_46EF43E43640;
      a47 = &unk_46EF43E2E23E;
      a48 = sub_46EF3E749120;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v50 + 1720LL))(
                            v50,
                            v49,
                            &v51,
                            15);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v50 + 1824LL))(v50);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v50 + 128LL))(v50);
      }
    }
  }
  return result;
}
