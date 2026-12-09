
// Description: Java 25 in-memory RAM DbIO implementation for SubProject.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.internet.internetram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import com.tournamenthouse.mms.v1_1.movmemsys.movmemsys.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import com.tournamenthouse.mms.v1_1.movmemsys.movmemsys.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import com.tournamenthouse.mms.v1_1.movmemsys.movmemsysobj.*;

/*
 *	InterNetRamSubProjectTable in-memory RAM DbIO implementation
 *	for SubProject.
 */
public class InterNetRamSubProjectTable
	implements IInterNetSubProjectTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffSubProject > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffSubProject >();
	private Map< InterNetBuffSubProjectByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffSubProject >> dictByTenantIdx
		= new HashMap< InterNetBuffSubProjectByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffSubProject >>();
	private Map< InterNetBuffSubProjectByTopProjectIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffSubProject >> dictByTopProjectIdx
		= new HashMap< InterNetBuffSubProjectByTopProjectIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffSubProject >>();
	private Map< InterNetBuffSubProjectByNameIdxKey,
			InterNetBuffSubProject > dictByNameIdx
		= new HashMap< InterNetBuffSubProjectByNameIdxKey,
			InterNetBuffSubProject >();

	public InterNetRamSubProjectTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffSubProject ensureRec(IInterNetSubProject rec) {
		return (((InterNetBuffSubProjectFactoryService)(schema.getInterNetBuffFactory().getFactorySubProject())).ensureRec(rec));
	}

	@Override
	public IInterNetSubProject createSubProject( ISecureAuthorization Authorization,
		IInterNetSubProject iBuff )
	{
		final String S_ProcName = "createSubProject";
		
		InterNetBuffSubProject Buff = (InterNetBuffSubProject)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextSubProjectIdGen();
		Buff.setRequiredId( pkey );
		InterNetBuffSubProjectByTenantIdxKey keyTenantIdx = (InterNetBuffSubProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffSubProjectByTopProjectIdxKey keyTopProjectIdx = (InterNetBuffSubProjectByTopProjectIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTopProjectIdxKey();
		keyTopProjectIdx.setRequiredTopProjectId( Buff.getRequiredTopProjectId() );

		InterNetBuffSubProjectByNameIdxKey keyNameIdx = (InterNetBuffSubProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByNameIdxKey();
		keyNameIdx.setRequiredTopProjectId( Buff.getRequiredTopProjectId() );
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SubProjectNameIdx",
				"SubProjectNameIdx",
				keyNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTopProject().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTopProjectId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"ParentTopProject",
						"ParentTopProject",
						"TopProject",
						"TopProject",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffSubProject > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffSubProject >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffSubProject > subdictTopProjectIdx;
		if( dictByTopProjectIdx.containsKey( keyTopProjectIdx ) ) {
			subdictTopProjectIdx = dictByTopProjectIdx.get( keyTopProjectIdx );
		}
		else {
			subdictTopProjectIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffSubProject >();
			dictByTopProjectIdx.put( keyTopProjectIdx, subdictTopProjectIdx );
		}
		subdictTopProjectIdx.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetSubProject.CLASS_CODE) {
				InterNetBuffSubProject retbuff = ((InterNetBuffSubProject)(schema.getInterNetBuffFactory().getFactorySubProject().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetSubProject readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamSubProject.readDerived";
		IInterNetSubProject buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetSubProject lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamSubProject.lockDerived";
		IInterNetSubProject buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetSubProject[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamSubProject.readAllDerived";
		IInterNetSubProject[] retList = new IInterNetSubProject[ dictByPKey.values().size() ];
		Iterator< InterNetBuffSubProject > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetSubProject[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "InterNetRamSubProject.readDerivedByTenantIdx";
		InterNetBuffSubProjectByTenantIdxKey key = (InterNetBuffSubProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IInterNetSubProject[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffSubProject > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IInterNetSubProject[ subdictTenantIdx.size() ];
			Iterator< InterNetBuffSubProject > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffSubProject > subdictTenantIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffSubProject >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IInterNetSubProject[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetSubProject[] readDerivedByTopProjectIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TopProjectId )
	{
		final String S_ProcName = "InterNetRamSubProject.readDerivedByTopProjectIdx";
		InterNetBuffSubProjectByTopProjectIdxKey key = (InterNetBuffSubProjectByTopProjectIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTopProjectIdxKey();

		key.setRequiredTopProjectId( TopProjectId );
		IInterNetSubProject[] recArray;
		if( dictByTopProjectIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffSubProject > subdictTopProjectIdx
				= dictByTopProjectIdx.get( key );
			recArray = new IInterNetSubProject[ subdictTopProjectIdx.size() ];
			Iterator< InterNetBuffSubProject > iter = subdictTopProjectIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffSubProject > subdictTopProjectIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffSubProject >();
			dictByTopProjectIdx.put( key, subdictTopProjectIdx );
			recArray = new IInterNetSubProject[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetSubProject readDerivedByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TopProjectId,
		String Name )
	{
		final String S_ProcName = "InterNetRamSubProject.readDerivedByNameIdx";
		InterNetBuffSubProjectByNameIdxKey key = (InterNetBuffSubProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByNameIdxKey();

		key.setRequiredTopProjectId( TopProjectId );
		key.setRequiredName( Name );
		IInterNetSubProject buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetSubProject readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "InterNetRamSubProject.readDerivedByIdIdx() ";
		IInterNetSubProject buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetSubProject readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamSubProject.readRec";
		IInterNetSubProject buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetSubProject.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetSubProject lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetSubProject buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetSubProject.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetSubProject[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamSubProject.readAllRec";
		IInterNetSubProject buff;
		ArrayList<IInterNetSubProject> filteredList = new ArrayList<IInterNetSubProject>();
		IInterNetSubProject[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetSubProject.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetSubProject[0] ) );
	}

	@Override
	public IInterNetSubProject readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "InterNetRamSubProject.readRecByIdIdx() ";
		IInterNetSubProject buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetSubProject.CLASS_CODE ) ) {
			return( (IInterNetSubProject)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetSubProject[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "InterNetRamSubProject.readRecByTenantIdx() ";
		IInterNetSubProject buff;
		ArrayList<IInterNetSubProject> filteredList = new ArrayList<IInterNetSubProject>();
		IInterNetSubProject[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetSubProject.CLASS_CODE ) ) {
				filteredList.add( (IInterNetSubProject)buff );
			}
		}
		return( filteredList.toArray( new IInterNetSubProject[0] ) );
	}

	@Override
	public IInterNetSubProject[] readRecByTopProjectIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TopProjectId )
	{
		final String S_ProcName = "InterNetRamSubProject.readRecByTopProjectIdx() ";
		IInterNetSubProject buff;
		ArrayList<IInterNetSubProject> filteredList = new ArrayList<IInterNetSubProject>();
		IInterNetSubProject[] buffList = readDerivedByTopProjectIdx( Authorization,
			TopProjectId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetSubProject.CLASS_CODE ) ) {
				filteredList.add( (IInterNetSubProject)buff );
			}
		}
		return( filteredList.toArray( new IInterNetSubProject[0] ) );
	}

	@Override
	public IInterNetSubProject readRecByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TopProjectId,
		String Name )
	{
		final String S_ProcName = "InterNetRamSubProject.readRecByNameIdx() ";
		IInterNetSubProject buff = readDerivedByNameIdx( Authorization,
			TopProjectId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetSubProject.CLASS_CODE ) ) {
			return( (IInterNetSubProject)buff );
		}
		else {
			return( null );
		}
	}

	public IInterNetSubProject updateSubProject( ISecureAuthorization Authorization,
		IInterNetSubProject iBuff )
	{
		InterNetBuffSubProject Buff = (InterNetBuffSubProject)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffSubProject existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSubProject",
				"Existing record not found",
				"Existing record not found",
				"SubProject",
				"SubProject",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSubProject",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffSubProjectByTenantIdxKey existingKeyTenantIdx = (InterNetBuffSubProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffSubProjectByTenantIdxKey newKeyTenantIdx = (InterNetBuffSubProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffSubProjectByTopProjectIdxKey existingKeyTopProjectIdx = (InterNetBuffSubProjectByTopProjectIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTopProjectIdxKey();
		existingKeyTopProjectIdx.setRequiredTopProjectId( existing.getRequiredTopProjectId() );

		InterNetBuffSubProjectByTopProjectIdxKey newKeyTopProjectIdx = (InterNetBuffSubProjectByTopProjectIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTopProjectIdxKey();
		newKeyTopProjectIdx.setRequiredTopProjectId( Buff.getRequiredTopProjectId() );

		InterNetBuffSubProjectByNameIdxKey existingKeyNameIdx = (InterNetBuffSubProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByNameIdxKey();
		existingKeyNameIdx.setRequiredTopProjectId( existing.getRequiredTopProjectId() );
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffSubProjectByNameIdxKey newKeyNameIdx = (InterNetBuffSubProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByNameIdxKey();
		newKeyNameIdx.setRequiredTopProjectId( Buff.getRequiredTopProjectId() );
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSubProject",
					"SubProjectNameIdx",
					"SubProjectNameIdx",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSubProject",
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTopProject().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTopProjectId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSubProject",
						"Container",
						"Container",
						"ParentTopProject",
						"ParentTopProject",
						"TopProject",
						"TopProject",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffSubProject > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffSubProject >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTopProjectIdx.get( existingKeyTopProjectIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTopProjectIdx.containsKey( newKeyTopProjectIdx ) ) {
			subdict = dictByTopProjectIdx.get( newKeyTopProjectIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffSubProject >();
			dictByTopProjectIdx.put( newKeyTopProjectIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSubProject( ISecureAuthorization Authorization,
		IInterNetSubProject iBuff )
	{
		final String S_ProcName = "InterNetRamSubProjectTable.deleteSubProject() ";
		InterNetBuffSubProject Buff = (InterNetBuffSubProject)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffSubProject existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSubProject",
				pkey );
		}
					schema.getTableMajorVersion().deleteMajorVersionBySubProjectIdx( Authorization,
						existing.getRequiredId() );
		InterNetBuffSubProjectByTenantIdxKey keyTenantIdx = (InterNetBuffSubProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffSubProjectByTopProjectIdxKey keyTopProjectIdx = (InterNetBuffSubProjectByTopProjectIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTopProjectIdxKey();
		keyTopProjectIdx.setRequiredTopProjectId( existing.getRequiredTopProjectId() );

		InterNetBuffSubProjectByNameIdxKey keyNameIdx = (InterNetBuffSubProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByNameIdxKey();
		keyNameIdx.setRequiredTopProjectId( existing.getRequiredTopProjectId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffSubProject > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByTopProjectIdx.get( keyTopProjectIdx );
		subdict.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	@Override
	public void deleteSubProjectByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffSubProject cur;
		LinkedList<InterNetBuffSubProject> matchSet = new LinkedList<InterNetBuffSubProject>();
		Iterator<InterNetBuffSubProject> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffSubProject> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffSubProject)(schema.getTableSubProject().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSubProject( Authorization, cur );
		}
	}

	@Override
	public void deleteSubProjectByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		InterNetBuffSubProjectByTenantIdxKey key = (InterNetBuffSubProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteSubProjectByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteSubProjectByTenantIdx( ISecureAuthorization Authorization,
		IInterNetSubProjectByTenantIdxKey argKey )
	{
		InterNetBuffSubProject cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffSubProject> matchSet = new LinkedList<InterNetBuffSubProject>();
		Iterator<InterNetBuffSubProject> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffSubProject> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffSubProject)(schema.getTableSubProject().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSubProject( Authorization, cur );
		}
	}

	@Override
	public void deleteSubProjectByTopProjectIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTopProjectId )
	{
		InterNetBuffSubProjectByTopProjectIdxKey key = (InterNetBuffSubProjectByTopProjectIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByTopProjectIdxKey();
		key.setRequiredTopProjectId( argTopProjectId );
		deleteSubProjectByTopProjectIdx( Authorization, key );
	}

	@Override
	public void deleteSubProjectByTopProjectIdx( ISecureAuthorization Authorization,
		IInterNetSubProjectByTopProjectIdxKey argKey )
	{
		InterNetBuffSubProject cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffSubProject> matchSet = new LinkedList<InterNetBuffSubProject>();
		Iterator<InterNetBuffSubProject> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffSubProject> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffSubProject)(schema.getTableSubProject().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSubProject( Authorization, cur );
		}
	}

	@Override
	public void deleteSubProjectByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTopProjectId,
		String argName )
	{
		InterNetBuffSubProjectByNameIdxKey key = (InterNetBuffSubProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactorySubProject().newByNameIdxKey();
		key.setRequiredTopProjectId( argTopProjectId );
		key.setRequiredName( argName );
		deleteSubProjectByNameIdx( Authorization, key );
	}

	@Override
	public void deleteSubProjectByNameIdx( ISecureAuthorization Authorization,
		IInterNetSubProjectByNameIdxKey argKey )
	{
		InterNetBuffSubProject cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffSubProject> matchSet = new LinkedList<InterNetBuffSubProject>();
		Iterator<InterNetBuffSubProject> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffSubProject> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffSubProject)(schema.getTableSubProject().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSubProject( Authorization, cur );
		}
	}
}
