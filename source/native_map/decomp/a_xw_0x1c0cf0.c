__int64 *__fastcall sub_46EF35CB0CF0(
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
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)())
{
  __int64 *result; // rax
  __int64 v64; // rdx
  __int64 v65; // rsi
  void *v66; // [rsp+228h] [rbp+20h] BYREF

  result = a2;
  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *result;
    if ( *result != 0 )
    {
      v66 = &unk_46EF43E2F09F;
      a5 = &unk_46EF43E47692;
      a6 = sub_46EF42C0EBB0;
      a7 = &unk_46EF43E2F2B4;
      a8 = &unk_46EF43E3E92C;
      a9 = sub_46EF42C0F7A0;
      a10 = &unk_46EF43E2E227;
      a11 = &unk_46EF43E2EC80;
      a12 = sub_46EF42C0F8A0;
      a13 = &unk_46EF43E2E242;
      a14 = &unk_46EF43E2E591;
      a15 = sub_46EF42C10190;
      a16 = &unk_46EF43E2E242;
      a17 = &unk_46EF43E2E597;
      a18 = sub_46EF42C124A0;
      a19 = &unk_46EF43E2E242;
      a20 = &unk_46EF43E2E5A0;
      a21 = sub_46EF42C125A0;
      a22 = &unk_46EF43E2E242;
      a23 = &unk_46EF43E2E4C0;
      a24 = sub_46EF42C131A0;
      a25 = &unk_46EF43E2F344;
      a26 = &unk_46EF43E2E238;
      a27 = sub_46EF42C14410;
      a28 = &unk_46EF43E2E242;
      a29 = &unk_46EF43E2E23E;
      a30 = sub_46EF42C152D0;
      a31 = &unk_46EF43E2F340;
      a32 = &unk_46EF43E2E250;
      a33 = sub_46EF42C16C90;
      a34 = &unk_46EF43E2E587;
      a35 = &unk_46EF43E2E270;
      a36 = sub_46EF42C17470;
      a37 = &unk_46EF43E2E612;
      a38 = &unk_46EF43E2E270;
      a39 = sub_46EF42C178F0;
      a40 = &unk_46EF43E2E56E;
      a41 = &unk_46EF43E2E2D0;
      a42 = sub_46EF42C17CD0;
      a43 = &unk_46EF43E2E587;
      a44 = &unk_46EF43E2E2F0;
      a45 = sub_46EF42C19CB0;
      a46 = &unk_46EF43E2E612;
      a47 = &unk_46EF43E2E2F0;
      a48 = sub_46EF42C1A430;
      a49 = &unk_46EF43E2F38B;
      a50 = &unk_46EF43E2E360;
      a51 = sub_46EF42C1A890;
      a52 = &unk_46EF43E2E2C0;
      a53 = &unk_46EF43E2E380;
      a54 = sub_46EF42C1DDB0;
      a55 = &unk_46EF43E2E2C0;
      a56 = &unk_46EF43E2E420;
      a57 = sub_46EF42C1FBD0;
      a58 = &unk_46EF43E2E354;
      a59 = &unk_46EF43E2E4C0;
      a60 = sub_46EF42C20250;
      a61 = &unk_46EF43E48270;
      a62 = &unk_46EF43E2E23E;
      a63 = sub_46EF42C21400;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(
                            v65,
                            v64,
                            &v66,
                            20);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
  return result;
}
