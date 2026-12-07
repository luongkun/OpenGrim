__int64 *__fastcall sub_46EF35CB7E70(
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
      v66 = &unk_46EF43E2E978;
      a5 = &unk_46EF43E48AF0;
      a6 = sub_46EF375D5340;
      a7 = &unk_46EF43E2EF48;
      a8 = &unk_46EF43E2EF60;
      a9 = sub_46EF375D54D0;
      a10 = &unk_46EF43E2EF75;
      a11 = &unk_46EF43E2E713;
      a12 = sub_46EF375D6850;
      a13 = &unk_46EF43E2EF7E;
      a14 = &unk_46EF43E2EF90;
      a15 = sub_46EF375D7C80;
      a16 = &unk_46EF43E48B0B;
      a17 = &unk_46EF43E3A139;
      a18 = sub_46EF375D9070;
      a19 = &unk_46EF43E48B0E;
      a20 = &unk_46EF43E3034E;
      a21 = sub_46EF375D9170;
      a22 = &unk_46EF43E48B11;
      a23 = &unk_46EF43E2EFF2;
      a24 = sub_46EF375D9270;
      a25 = &unk_46EF43E48B14;
      a26 = &unk_46EF43E2E64E;
      a27 = sub_46EF375D9370;
      a28 = &unk_46EF43E48B17;
      a29 = &unk_46EF43E48B1A;
      a30 = sub_46EF375D9480;
      a31 = &unk_46EF43E48B23;
      a32 = &unk_46EF43E48B26;
      a33 = sub_46EF375D9580;
      a34 = &unk_46EF43E48B2F;
      a35 = &unk_46EF43E402E2;
      a36 = sub_46EF375D9680;
      a37 = &unk_46EF43E48B32;
      a38 = &unk_46EF43E2E64E;
      a39 = sub_46EF375D9780;
      a40 = &unk_46EF43E48B35;
      a41 = &unk_46EF43E2E713;
      a42 = sub_46EF375D9890;
      a43 = &unk_46EF43E48B38;
      a44 = &unk_46EF43E2E564;
      a45 = sub_46EF375D9990;
      a46 = &unk_46EF43E48B3B;
      a47 = &unk_46EF43E2E564;
      a48 = sub_46EF375D9A90;
      a49 = &unk_46EF43E48B3E;
      a50 = &unk_46EF43E2E564;
      a51 = sub_46EF375D9B90;
      a52 = &unk_46EF43E48B41;
      a53 = &unk_46EF43E2E564;
      a54 = sub_46EF375D9C90;
      a55 = &unk_46EF43E48B44;
      a56 = &unk_46EF43E2E564;
      a57 = sub_46EF375D9D90;
      a58 = &unk_46EF43E48B47;
      a59 = &unk_46EF43E2E564;
      a60 = sub_46EF375D9E90;
      a61 = &unk_46EF43E48B50;
      a62 = &unk_46EF43E2E23E;
      a63 = sub_46EF375D9F90;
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
