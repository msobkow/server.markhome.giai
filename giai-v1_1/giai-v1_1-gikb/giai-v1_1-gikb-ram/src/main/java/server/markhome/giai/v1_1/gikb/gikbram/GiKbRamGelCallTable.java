
// Description: Java 25 in-memory RAM DbIO implementation for GelCall.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamGelCallTable in-memory RAM DbIO implementation
 *	for GelCall.
 */
public class GiKbRamGelCallTable
	implements IGiKbGelCallTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelInstructionPKey,
				GiKbBuffGelCall > dictByPKey
		= new HashMap< IGiKbGelInstructionPKey,
				GiKbBuffGelCall >();
	private Map< GiKbBuffGelCallByCacheIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >> dictByCacheIdx
		= new HashMap< GiKbBuffGelCallByCacheIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >>();
	private Map< GiKbBuffGelCallBySeqIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >> dictBySeqIdx
		= new HashMap< GiKbBuffGelCallBySeqIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >>();
	private Map< GiKbBuffGelCallByCallInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >> dictByCallInstIdx
		= new HashMap< GiKbBuffGelCallByCallInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >>();
	private Map< GiKbBuffGelCallByPrevInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >> dictByPrevInstIdx
		= new HashMap< GiKbBuffGelCallByPrevInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >>();
	private Map< GiKbBuffGelCallByNextInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >> dictByNextInstIdx
		= new HashMap< GiKbBuffGelCallByNextInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelCall >>();

	public GiKbRamGelCallTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGelInstruction ensureRec(IGiKbGelInstruction rec) {
		if (rec == null) {
			return( null );
		}
		else {
			return (((GiKbBuffGelInstructionFactoryService)(schema.getGiKbBuffFactory().getFactoryGelInstruction())).ensureRec(rec));
		}
	}

	@Override
	public IGiKbGelCall createGelCall( IGiKbAuthorization Authorization,
		IGiKbGelCall iBuff )
	{
		final String S_ProcName = "createGelCall";
		
		GiKbBuffGelCall Buff = (GiKbBuffGelCall)(schema.getTableGelInstruction().createGelInstruction( Authorization,
			iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelCallByCacheIdxKey keyCacheIdx = (GiKbBuffGelCallByCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCacheIdxKey();
		keyCacheIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyCacheIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );

		GiKbBuffGelCallBySeqIdxKey keySeqIdx = (GiKbBuffGelCallBySeqIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newBySeqIdxKey();
		keySeqIdx.setOptionalSeqInstTenantId( Buff.getOptionalSeqInstTenantId() );
		keySeqIdx.setOptionalSeqInstGelCacheId( Buff.getOptionalSeqInstGelCacheId() );
		keySeqIdx.setOptionalSeqInstId( Buff.getOptionalSeqInstId() );

		GiKbBuffGelCallByCallInstIdxKey keyCallInstIdx = (GiKbBuffGelCallByCallInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCallInstIdxKey();
		keyCallInstIdx.setOptionalCallInstTenantId( Buff.getOptionalCallInstTenantId() );
		keyCallInstIdx.setOptionalCallInstGelCacheId( Buff.getOptionalCallInstGelCacheId() );
		keyCallInstIdx.setOptionalCallInstId( Buff.getOptionalCallInstId() );

		GiKbBuffGelCallByPrevInstIdxKey keyPrevInstIdx = (GiKbBuffGelCallByPrevInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByPrevInstIdxKey();
		keyPrevInstIdx.setOptionalPrevInstTenantId( Buff.getOptionalPrevInstTenantId() );
		keyPrevInstIdx.setOptionalPrevInstGelCacheId( Buff.getOptionalPrevInstGelCacheId() );
		keyPrevInstIdx.setOptionalPrevInstGelInstId( Buff.getOptionalPrevInstGelInstId() );

		GiKbBuffGelCallByNextInstIdxKey keyNextInstIdx = (GiKbBuffGelCallByNextInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByNextInstIdxKey();
		keyNextInstIdx.setOptionalNextInstTenantId( Buff.getOptionalNextInstTenantId() );
		keyNextInstIdx.setOptionalNextInstGelCacheId( Buff.getOptionalNextInstGelCacheId() );
		keyNextInstIdx.setOptionalNextInstGelInstId( Buff.getOptionalNextInstGelInstId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelInstruction",
						"GelInstruction",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictCacheIdx;
		if( dictByCacheIdx.containsKey( keyCacheIdx ) ) {
			subdictCacheIdx = dictByCacheIdx.get( keyCacheIdx );
		}
		else {
			subdictCacheIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByCacheIdx.put( keyCacheIdx, subdictCacheIdx );
		}
		subdictCacheIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictSeqIdx;
		if( dictBySeqIdx.containsKey( keySeqIdx ) ) {
			subdictSeqIdx = dictBySeqIdx.get( keySeqIdx );
		}
		else {
			subdictSeqIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictBySeqIdx.put( keySeqIdx, subdictSeqIdx );
		}
		subdictSeqIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictCallInstIdx;
		if( dictByCallInstIdx.containsKey( keyCallInstIdx ) ) {
			subdictCallInstIdx = dictByCallInstIdx.get( keyCallInstIdx );
		}
		else {
			subdictCallInstIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByCallInstIdx.put( keyCallInstIdx, subdictCallInstIdx );
		}
		subdictCallInstIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictPrevInstIdx;
		if( dictByPrevInstIdx.containsKey( keyPrevInstIdx ) ) {
			subdictPrevInstIdx = dictByPrevInstIdx.get( keyPrevInstIdx );
		}
		else {
			subdictPrevInstIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByPrevInstIdx.put( keyPrevInstIdx, subdictPrevInstIdx );
		}
		subdictPrevInstIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictNextInstIdx;
		if( dictByNextInstIdx.containsKey( keyNextInstIdx ) ) {
			subdictNextInstIdx = dictByNextInstIdx.get( keyNextInstIdx );
		}
		else {
			subdictNextInstIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByNextInstIdx.put( keyNextInstIdx, subdictNextInstIdx );
		}
		subdictNextInstIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelCall.CLASS_CODE) {
				GiKbBuffGelCall retbuff = ((GiKbBuffGelCall)(schema.getGiKbBuffFactory().getFactoryGelCall().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelCall readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelCacheId = GelCacheId;
			if (testGelCacheId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelInstId = GelInstId;
			if (testGelInstId == null) {
				return( null );
			}
		}
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGelCall readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelCall.readDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelCall buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCall lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelCall.lockDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelCall buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCall[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelCall.readAllDerived";
		IGiKbGelCall[] retList = new IGiKbGelCall[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelCall > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelCall[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByTenantIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelCall ) ) {
					filteredList.add( (IGiKbGelCall)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelCall[0] ) );
		}
	}

	@Override
	public IGiKbGelCall[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByGelCacheIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelCall ) ) {
					filteredList.add( (IGiKbGelCall)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelCall[0] ) );
		}
	}

	@Override
	public IGiKbGelCall[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByChainIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelCall ) ) {
					filteredList.add( (IGiKbGelCall)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelCall[0] ) );
		}
	}

	@Override
	public IGiKbGelCall[] readDerivedByCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelCall.readDerivedByCacheIdx";
		GiKbBuffGelCallByCacheIdxKey key = (GiKbBuffGelCallByCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCacheIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		IGiKbGelCall[] recArray;
		if( dictByCacheIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictCacheIdx
				= dictByCacheIdx.get( key );
			recArray = new IGiKbGelCall[ subdictCacheIdx.size() ];
			Iterator< GiKbBuffGelCall > iter = subdictCacheIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictCacheIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByCacheIdx.put( key, subdictCacheIdx );
			recArray = new IGiKbGelCall[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelCall[] readDerivedBySeqIdx( IGiKbAuthorization Authorization,
		Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		final String S_ProcName = "GiKbRamGelCall.readDerivedBySeqIdx";
		GiKbBuffGelCallBySeqIdxKey key = (GiKbBuffGelCallBySeqIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newBySeqIdxKey();

		key.setOptionalSeqInstTenantId( SeqInstTenantId );
		key.setOptionalSeqInstGelCacheId( SeqInstGelCacheId );
		key.setOptionalSeqInstId( SeqInstId );
		IGiKbGelCall[] recArray;
		if( dictBySeqIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictSeqIdx
				= dictBySeqIdx.get( key );
			recArray = new IGiKbGelCall[ subdictSeqIdx.size() ];
			Iterator< GiKbBuffGelCall > iter = subdictSeqIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictSeqIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictBySeqIdx.put( key, subdictSeqIdx );
			recArray = new IGiKbGelCall[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelCall[] readDerivedByCallInstIdx( IGiKbAuthorization Authorization,
		Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		final String S_ProcName = "GiKbRamGelCall.readDerivedByCallInstIdx";
		GiKbBuffGelCallByCallInstIdxKey key = (GiKbBuffGelCallByCallInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCallInstIdxKey();

		key.setOptionalCallInstTenantId( CallInstTenantId );
		key.setOptionalCallInstGelCacheId( CallInstGelCacheId );
		key.setOptionalCallInstId( CallInstId );
		IGiKbGelCall[] recArray;
		if( dictByCallInstIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictCallInstIdx
				= dictByCallInstIdx.get( key );
			recArray = new IGiKbGelCall[ subdictCallInstIdx.size() ];
			Iterator< GiKbBuffGelCall > iter = subdictCallInstIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictCallInstIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByCallInstIdx.put( key, subdictCallInstIdx );
			recArray = new IGiKbGelCall[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelCall[] readDerivedByPrevInstIdx( IGiKbAuthorization Authorization,
		Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelCall.readDerivedByPrevInstIdx";
		GiKbBuffGelCallByPrevInstIdxKey key = (GiKbBuffGelCallByPrevInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByPrevInstIdxKey();

		key.setOptionalPrevInstTenantId( PrevInstTenantId );
		key.setOptionalPrevInstGelCacheId( PrevInstGelCacheId );
		key.setOptionalPrevInstGelInstId( PrevInstGelInstId );
		IGiKbGelCall[] recArray;
		if( dictByPrevInstIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictPrevInstIdx
				= dictByPrevInstIdx.get( key );
			recArray = new IGiKbGelCall[ subdictPrevInstIdx.size() ];
			Iterator< GiKbBuffGelCall > iter = subdictPrevInstIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictPrevInstIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByPrevInstIdx.put( key, subdictPrevInstIdx );
			recArray = new IGiKbGelCall[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelCall[] readDerivedByNextInstIdx( IGiKbAuthorization Authorization,
		Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelCall.readDerivedByNextInstIdx";
		GiKbBuffGelCallByNextInstIdxKey key = (GiKbBuffGelCallByNextInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByNextInstIdxKey();

		key.setOptionalNextInstTenantId( NextInstTenantId );
		key.setOptionalNextInstGelCacheId( NextInstGelCacheId );
		key.setOptionalNextInstGelInstId( NextInstGelInstId );
		IGiKbGelCall[] recArray;
		if( dictByNextInstIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictNextInstIdx
				= dictByNextInstIdx.get( key );
			recArray = new IGiKbGelCall[ subdictNextInstIdx.size() ];
			Iterator< GiKbBuffGelCall > iter = subdictNextInstIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdictNextInstIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByNextInstIdx.put( key, subdictNextInstIdx );
			recArray = new IGiKbGelCall[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelCall readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByPIdx() ";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelCall buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCall readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGelCall readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelCall.readRec";
		IGiKbGelCall buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelCall.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCall lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelCall buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelCall.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCall[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelCall.readAllRec";
		IGiKbGelCall buff;
		ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
		IGiKbGelCall[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCall.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCall[0] ) );
	}

	@Override
	public IGiKbGelCall readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByPIdx() ";
		IGiKbGelCall buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
			return( (IGiKbGelCall)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelCall[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByTenantIdx() ";
		IGiKbGelCall buff;
		ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
		IGiKbGelCall[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelCall)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCall[0] ) );
	}

	@Override
	public IGiKbGelCall[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByGelCacheIdx() ";
		IGiKbGelCall buff;
		ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
		IGiKbGelCall[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelCall)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCall[0] ) );
	}

	@Override
	public IGiKbGelCall[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByChainIdx() ";
		IGiKbGelCall buff;
		ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
		IGiKbGelCall[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelCall)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCall[0] ) );
	}

	@Override
	public IGiKbGelCall[] readRecByCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelCall.readRecByCacheIdx() ";
		IGiKbGelCall buff;
		ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
		IGiKbGelCall[] buffList = readDerivedByCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCall.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelCall)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCall[0] ) );
	}

	@Override
	public IGiKbGelCall[] readRecBySeqIdx( IGiKbAuthorization Authorization,
		Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		final String S_ProcName = "GiKbRamGelCall.readRecBySeqIdx() ";
		IGiKbGelCall buff;
		ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
		IGiKbGelCall[] buffList = readDerivedBySeqIdx( Authorization,
			SeqInstTenantId,
			SeqInstGelCacheId,
			SeqInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCall.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelCall)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCall[0] ) );
	}

	@Override
	public IGiKbGelCall[] readRecByCallInstIdx( IGiKbAuthorization Authorization,
		Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		final String S_ProcName = "GiKbRamGelCall.readRecByCallInstIdx() ";
		IGiKbGelCall buff;
		ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
		IGiKbGelCall[] buffList = readDerivedByCallInstIdx( Authorization,
			CallInstTenantId,
			CallInstGelCacheId,
			CallInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCall.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelCall)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCall[0] ) );
	}

	@Override
	public IGiKbGelCall[] readRecByPrevInstIdx( IGiKbAuthorization Authorization,
		Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelCall.readRecByPrevInstIdx() ";
		IGiKbGelCall buff;
		ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
		IGiKbGelCall[] buffList = readDerivedByPrevInstIdx( Authorization,
			PrevInstTenantId,
			PrevInstGelCacheId,
			PrevInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCall.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelCall)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCall[0] ) );
	}

	@Override
	public IGiKbGelCall[] readRecByNextInstIdx( IGiKbAuthorization Authorization,
		Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelCall.readRecByNextInstIdx() ";
		IGiKbGelCall buff;
		ArrayList<IGiKbGelCall> filteredList = new ArrayList<IGiKbGelCall>();
		IGiKbGelCall[] buffList = readDerivedByNextInstIdx( Authorization,
			NextInstTenantId,
			NextInstGelCacheId,
			NextInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCall.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelCall)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCall[0] ) );
	}

	@Override
	public IGiKbGelCall updateGelCall( IGiKbAuthorization Authorization,
		IGiKbGelCall iBuff )
	{
		GiKbBuffGelCall Buff = (GiKbBuffGelCall)(schema.getTableGelInstruction().updateGelInstruction( Authorization,	iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelCall existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelCall",
				"Existing record not found",
				"Existing record not found",
				"GelCall",
				"GelCall",
				pkey );
		}
		GiKbBuffGelCallByCacheIdxKey existingKeyCacheIdx = (GiKbBuffGelCallByCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCacheIdxKey();
		existingKeyCacheIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyCacheIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		GiKbBuffGelCallByCacheIdxKey newKeyCacheIdx = (GiKbBuffGelCallByCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCacheIdxKey();
		newKeyCacheIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyCacheIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );

		GiKbBuffGelCallBySeqIdxKey existingKeySeqIdx = (GiKbBuffGelCallBySeqIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newBySeqIdxKey();
		existingKeySeqIdx.setOptionalSeqInstTenantId( existing.getOptionalSeqInstTenantId() );
		existingKeySeqIdx.setOptionalSeqInstGelCacheId( existing.getOptionalSeqInstGelCacheId() );
		existingKeySeqIdx.setOptionalSeqInstId( existing.getOptionalSeqInstId() );

		GiKbBuffGelCallBySeqIdxKey newKeySeqIdx = (GiKbBuffGelCallBySeqIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newBySeqIdxKey();
		newKeySeqIdx.setOptionalSeqInstTenantId( Buff.getOptionalSeqInstTenantId() );
		newKeySeqIdx.setOptionalSeqInstGelCacheId( Buff.getOptionalSeqInstGelCacheId() );
		newKeySeqIdx.setOptionalSeqInstId( Buff.getOptionalSeqInstId() );

		GiKbBuffGelCallByCallInstIdxKey existingKeyCallInstIdx = (GiKbBuffGelCallByCallInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCallInstIdxKey();
		existingKeyCallInstIdx.setOptionalCallInstTenantId( existing.getOptionalCallInstTenantId() );
		existingKeyCallInstIdx.setOptionalCallInstGelCacheId( existing.getOptionalCallInstGelCacheId() );
		existingKeyCallInstIdx.setOptionalCallInstId( existing.getOptionalCallInstId() );

		GiKbBuffGelCallByCallInstIdxKey newKeyCallInstIdx = (GiKbBuffGelCallByCallInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCallInstIdxKey();
		newKeyCallInstIdx.setOptionalCallInstTenantId( Buff.getOptionalCallInstTenantId() );
		newKeyCallInstIdx.setOptionalCallInstGelCacheId( Buff.getOptionalCallInstGelCacheId() );
		newKeyCallInstIdx.setOptionalCallInstId( Buff.getOptionalCallInstId() );

		GiKbBuffGelCallByPrevInstIdxKey existingKeyPrevInstIdx = (GiKbBuffGelCallByPrevInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByPrevInstIdxKey();
		existingKeyPrevInstIdx.setOptionalPrevInstTenantId( existing.getOptionalPrevInstTenantId() );
		existingKeyPrevInstIdx.setOptionalPrevInstGelCacheId( existing.getOptionalPrevInstGelCacheId() );
		existingKeyPrevInstIdx.setOptionalPrevInstGelInstId( existing.getOptionalPrevInstGelInstId() );

		GiKbBuffGelCallByPrevInstIdxKey newKeyPrevInstIdx = (GiKbBuffGelCallByPrevInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByPrevInstIdxKey();
		newKeyPrevInstIdx.setOptionalPrevInstTenantId( Buff.getOptionalPrevInstTenantId() );
		newKeyPrevInstIdx.setOptionalPrevInstGelCacheId( Buff.getOptionalPrevInstGelCacheId() );
		newKeyPrevInstIdx.setOptionalPrevInstGelInstId( Buff.getOptionalPrevInstGelInstId() );

		GiKbBuffGelCallByNextInstIdxKey existingKeyNextInstIdx = (GiKbBuffGelCallByNextInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByNextInstIdxKey();
		existingKeyNextInstIdx.setOptionalNextInstTenantId( existing.getOptionalNextInstTenantId() );
		existingKeyNextInstIdx.setOptionalNextInstGelCacheId( existing.getOptionalNextInstGelCacheId() );
		existingKeyNextInstIdx.setOptionalNextInstGelInstId( existing.getOptionalNextInstGelInstId() );

		GiKbBuffGelCallByNextInstIdxKey newKeyNextInstIdx = (GiKbBuffGelCallByNextInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByNextInstIdxKey();
		newKeyNextInstIdx.setOptionalNextInstTenantId( Buff.getOptionalNextInstTenantId() );
		newKeyNextInstIdx.setOptionalNextInstGelCacheId( Buff.getOptionalNextInstGelCacheId() );
		newKeyNextInstIdx.setOptionalNextInstGelInstId( Buff.getOptionalNextInstGelInstId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelCall",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelInstruction",
						"GelInstruction",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByCacheIdx.get( existingKeyCacheIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByCacheIdx.containsKey( newKeyCacheIdx ) ) {
			subdict = dictByCacheIdx.get( newKeyCacheIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByCacheIdx.put( newKeyCacheIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictBySeqIdx.get( existingKeySeqIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySeqIdx.containsKey( newKeySeqIdx ) ) {
			subdict = dictBySeqIdx.get( newKeySeqIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictBySeqIdx.put( newKeySeqIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByCallInstIdx.get( existingKeyCallInstIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByCallInstIdx.containsKey( newKeyCallInstIdx ) ) {
			subdict = dictByCallInstIdx.get( newKeyCallInstIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByCallInstIdx.put( newKeyCallInstIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByPrevInstIdx.get( existingKeyPrevInstIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByPrevInstIdx.containsKey( newKeyPrevInstIdx ) ) {
			subdict = dictByPrevInstIdx.get( newKeyPrevInstIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByPrevInstIdx.put( newKeyPrevInstIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByNextInstIdx.get( existingKeyNextInstIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByNextInstIdx.containsKey( newKeyNextInstIdx ) ) {
			subdict = dictByNextInstIdx.get( newKeyNextInstIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelCall >();
			dictByNextInstIdx.put( newKeyNextInstIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelCall( IGiKbAuthorization Authorization,
		IGiKbGelCall iBuff )
	{
		final String S_ProcName = "GiKbRamGelCallTable.deleteGelCall() ";
		GiKbBuffGelCall Buff = (GiKbBuffGelCall)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(Buff.getPKey());
		GiKbBuffGelCall existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelCall",
				pkey );
		}
		GiKbBuffGelCallByCacheIdxKey keyCacheIdx = (GiKbBuffGelCallByCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCacheIdxKey();
		keyCacheIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyCacheIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		GiKbBuffGelCallBySeqIdxKey keySeqIdx = (GiKbBuffGelCallBySeqIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newBySeqIdxKey();
		keySeqIdx.setOptionalSeqInstTenantId( existing.getOptionalSeqInstTenantId() );
		keySeqIdx.setOptionalSeqInstGelCacheId( existing.getOptionalSeqInstGelCacheId() );
		keySeqIdx.setOptionalSeqInstId( existing.getOptionalSeqInstId() );

		GiKbBuffGelCallByCallInstIdxKey keyCallInstIdx = (GiKbBuffGelCallByCallInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCallInstIdxKey();
		keyCallInstIdx.setOptionalCallInstTenantId( existing.getOptionalCallInstTenantId() );
		keyCallInstIdx.setOptionalCallInstGelCacheId( existing.getOptionalCallInstGelCacheId() );
		keyCallInstIdx.setOptionalCallInstId( existing.getOptionalCallInstId() );

		GiKbBuffGelCallByPrevInstIdxKey keyPrevInstIdx = (GiKbBuffGelCallByPrevInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByPrevInstIdxKey();
		keyPrevInstIdx.setOptionalPrevInstTenantId( existing.getOptionalPrevInstTenantId() );
		keyPrevInstIdx.setOptionalPrevInstGelCacheId( existing.getOptionalPrevInstGelCacheId() );
		keyPrevInstIdx.setOptionalPrevInstGelInstId( existing.getOptionalPrevInstGelInstId() );

		GiKbBuffGelCallByNextInstIdxKey keyNextInstIdx = (GiKbBuffGelCallByNextInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByNextInstIdxKey();
		keyNextInstIdx.setOptionalNextInstTenantId( existing.getOptionalNextInstTenantId() );
		keyNextInstIdx.setOptionalNextInstGelCacheId( existing.getOptionalNextInstGelCacheId() );
		keyNextInstIdx.setOptionalNextInstGelInstId( existing.getOptionalNextInstGelInstId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelCall > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByCacheIdx.get( keyCacheIdx );
		subdict.remove( pkey );

		subdict = dictBySeqIdx.get( keySeqIdx );
		subdict.remove( pkey );

		subdict = dictByCallInstIdx.get( keyCallInstIdx );
		subdict.remove( pkey );

		subdict = dictByPrevInstIdx.get( keyPrevInstIdx );
		subdict.remove( pkey );

		subdict = dictByNextInstIdx.get( keyNextInstIdx );
		subdict.remove( pkey );

		schema.getTableGelInstruction().deleteGelInstruction( Authorization,
			Buff );
	}
	@Override
	public void deleteGelCallByCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelCallByCacheIdxKey key = (GiKbBuffGelCallByCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelCallByCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelCallByCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelCallByCacheIdxKey argKey )
	{
		GiKbBuffGelCall cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCall> matchSet = new LinkedList<GiKbBuffGelCall>();
		Iterator<GiKbBuffGelCall> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCall> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCall)(schema.getTableGelCall().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelCall( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCallBySeqIdx( IGiKbAuthorization Authorization,
		Long argSeqInstTenantId,
		Long argSeqInstGelCacheId,
		Long argSeqInstId )
	{
		GiKbBuffGelCallBySeqIdxKey key = (GiKbBuffGelCallBySeqIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newBySeqIdxKey();
		key.setOptionalSeqInstTenantId( argSeqInstTenantId );
		key.setOptionalSeqInstGelCacheId( argSeqInstGelCacheId );
		key.setOptionalSeqInstId( argSeqInstId );
		deleteGelCallBySeqIdx( Authorization, key );
	}

	@Override
	public void deleteGelCallBySeqIdx( IGiKbAuthorization Authorization,
		IGiKbGelCallBySeqIdxKey argKey )
	{
		GiKbBuffGelCall cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalSeqInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalSeqInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalSeqInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCall> matchSet = new LinkedList<GiKbBuffGelCall>();
		Iterator<GiKbBuffGelCall> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCall> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCall)(schema.getTableGelCall().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelCall( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCallByCallInstIdx( IGiKbAuthorization Authorization,
		Long argCallInstTenantId,
		Long argCallInstGelCacheId,
		Long argCallInstId )
	{
		GiKbBuffGelCallByCallInstIdxKey key = (GiKbBuffGelCallByCallInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByCallInstIdxKey();
		key.setOptionalCallInstTenantId( argCallInstTenantId );
		key.setOptionalCallInstGelCacheId( argCallInstGelCacheId );
		key.setOptionalCallInstId( argCallInstId );
		deleteGelCallByCallInstIdx( Authorization, key );
	}

	@Override
	public void deleteGelCallByCallInstIdx( IGiKbAuthorization Authorization,
		IGiKbGelCallByCallInstIdxKey argKey )
	{
		GiKbBuffGelCall cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalCallInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalCallInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalCallInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCall> matchSet = new LinkedList<GiKbBuffGelCall>();
		Iterator<GiKbBuffGelCall> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCall> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCall)(schema.getTableGelCall().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelCall( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCallByPrevInstIdx( IGiKbAuthorization Authorization,
		Long argPrevInstTenantId,
		Long argPrevInstGelCacheId,
		Long argPrevInstGelInstId )
	{
		GiKbBuffGelCallByPrevInstIdxKey key = (GiKbBuffGelCallByPrevInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByPrevInstIdxKey();
		key.setOptionalPrevInstTenantId( argPrevInstTenantId );
		key.setOptionalPrevInstGelCacheId( argPrevInstGelCacheId );
		key.setOptionalPrevInstGelInstId( argPrevInstGelInstId );
		deleteGelCallByPrevInstIdx( Authorization, key );
	}

	@Override
	public void deleteGelCallByPrevInstIdx( IGiKbAuthorization Authorization,
		IGiKbGelCallByPrevInstIdxKey argKey )
	{
		GiKbBuffGelCall cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalPrevInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalPrevInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalPrevInstGelInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCall> matchSet = new LinkedList<GiKbBuffGelCall>();
		Iterator<GiKbBuffGelCall> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCall> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCall)(schema.getTableGelCall().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelCall( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCallByNextInstIdx( IGiKbAuthorization Authorization,
		Long argNextInstTenantId,
		Long argNextInstGelCacheId,
		Long argNextInstGelInstId )
	{
		GiKbBuffGelCallByNextInstIdxKey key = (GiKbBuffGelCallByNextInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelCall().newByNextInstIdxKey();
		key.setOptionalNextInstTenantId( argNextInstTenantId );
		key.setOptionalNextInstGelCacheId( argNextInstGelCacheId );
		key.setOptionalNextInstGelInstId( argNextInstGelInstId );
		deleteGelCallByNextInstIdx( Authorization, key );
	}

	@Override
	public void deleteGelCallByNextInstIdx( IGiKbAuthorization Authorization,
		IGiKbGelCallByNextInstIdxKey argKey )
	{
		GiKbBuffGelCall cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalNextInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalNextInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalNextInstGelInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCall> matchSet = new LinkedList<GiKbBuffGelCall>();
		Iterator<GiKbBuffGelCall> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCall> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCall)(schema.getTableGelCall().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelCall( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCallByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		deleteGelCallByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelCallByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		GiKbBuffGelInstructionPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGelCall cur;
		LinkedList<GiKbBuffGelCall> matchSet = new LinkedList<GiKbBuffGelCall>();
		Iterator<GiKbBuffGelCall> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCall> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCall)(schema.getTableGelCall().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelCall( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCallByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelCallByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelCallByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		GiKbBuffGelCall cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCall> matchSet = new LinkedList<GiKbBuffGelCall>();
		Iterator<GiKbBuffGelCall> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCall> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCall)(schema.getTableGelCall().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelCall( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCallByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelCallByGelCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelCallByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		GiKbBuffGelCall cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCall> matchSet = new LinkedList<GiKbBuffGelCall>();
		Iterator<GiKbBuffGelCall> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCall> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCall)(schema.getTableGelCall().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelCall( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCallByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelCallByChainIdx( Authorization, key );
	}

	@Override
	public void deleteGelCallByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		GiKbBuffGelCall cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalChainInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCall> matchSet = new LinkedList<GiKbBuffGelCall>();
		Iterator<GiKbBuffGelCall> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCall> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCall)(schema.getTableGelCall().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelCall( Authorization, cur );
		}
	}
}
