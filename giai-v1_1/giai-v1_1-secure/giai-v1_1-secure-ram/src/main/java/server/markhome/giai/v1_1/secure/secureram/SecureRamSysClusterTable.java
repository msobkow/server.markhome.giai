
// Description: Java 25 in-memory RAM DbIO implementation for SysCluster.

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

package server.markhome.giai.v1_1.secure.secureram;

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
 *	SecureRamSysClusterTable in-memory RAM DbIO implementation
 *	for SysCluster.
 */
public class SecureRamSysClusterTable
	implements ISecureSysClusterTable
{
	private ISecureSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				SecureBuffSysCluster > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				SecureBuffSysCluster >();
	private Map< SecureBuffSysClusterByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSysCluster >> dictByClusterIdx
		= new HashMap< SecureBuffSysClusterByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSysCluster >>();

	public SecureRamSysClusterTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffSysCluster ensureRec(ISecureSysCluster rec) {
		return (((SecureBuffSysClusterFactoryService)(schema.getSecureBuffFactory().getFactorySysCluster())).ensureRec(rec));
	}

	@Override
	public ISecureSysCluster createSysCluster( ISecureAuthorization Authorization,
		ISecureSysCluster iBuff )
	{
		final String S_ProcName = "createSysCluster";
		
		SecureBuffSysCluster Buff = (SecureBuffSysCluster)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = Buff.getRequiredSingletonId();
		Buff.setRequiredSingletonId( pkey );
		SecureBuffSysClusterByClusterIdxKey keyClusterIdx = (SecureBuffSysClusterByClusterIdxKey)schema.getSecureBuffFactory().getFactorySysCluster().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SysClusterCluster",
						"SysClusterCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, SecureBuffSysCluster > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSysCluster >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureSysCluster.CLASS_CODE) {
				SecureBuffSysCluster retbuff = ((SecureBuffSysCluster)(schema.getSecureBuffFactory().getFactorySysCluster().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureSysCluster readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSysCluster.readDerived";
		ISecureSysCluster buff;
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
	public ISecureSysCluster lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSysCluster.lockDerived";
		ISecureSysCluster buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSysCluster[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamSysCluster.readAllDerived";
		ISecureSysCluster[] retList = new ISecureSysCluster[ dictByPKey.values().size() ];
		Iterator< SecureBuffSysCluster > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureSysCluster[] readDerivedByClusterIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClusterId )
	{
		final String S_ProcName = "SecureRamSysCluster.readDerivedByClusterIdx";
		SecureBuffSysClusterByClusterIdxKey key = (SecureBuffSysClusterByClusterIdxKey)schema.getSecureBuffFactory().getFactorySysCluster().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		ISecureSysCluster[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSysCluster > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new ISecureSysCluster[ subdictClusterIdx.size() ];
			Iterator< SecureBuffSysCluster > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSysCluster > subdictClusterIdx
				= new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSysCluster >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new ISecureSysCluster[0];
		}
		return( recArray );
	}

	@Override
	public ISecureSysCluster readDerivedByIdIdx( ISecureAuthorization Authorization,
		int SingletonId )
	{
		final String S_ProcName = "SecureRamSysCluster.readDerivedByIdIdx() ";
		ISecureSysCluster buff;
		if( dictByPKey.containsKey( SingletonId ) ) {
			buff = dictByPKey.get( SingletonId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSysCluster readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSysCluster.readRec";
		ISecureSysCluster buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSysCluster.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSysCluster lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureSysCluster buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSysCluster.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSysCluster[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamSysCluster.readAllRec";
		ISecureSysCluster buff;
		ArrayList<ISecureSysCluster> filteredList = new ArrayList<ISecureSysCluster>();
		ISecureSysCluster[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSysCluster.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureSysCluster[0] ) );
	}

	@Override
	public ISecureSysCluster readRecByIdIdx( ISecureAuthorization Authorization,
		int SingletonId )
	{
		final String S_ProcName = "SecureRamSysCluster.readRecByIdIdx() ";
		ISecureSysCluster buff = readDerivedByIdIdx( Authorization,
			SingletonId );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureSysCluster.CLASS_CODE ) ) {
			return( (ISecureSysCluster)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureSysCluster[] readRecByClusterIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClusterId )
	{
		final String S_ProcName = "SecureRamSysCluster.readRecByClusterIdx() ";
		ISecureSysCluster buff;
		ArrayList<ISecureSysCluster> filteredList = new ArrayList<ISecureSysCluster>();
		ISecureSysCluster[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSysCluster.CLASS_CODE ) ) {
				filteredList.add( (ISecureSysCluster)buff );
			}
		}
		return( filteredList.toArray( new ISecureSysCluster[0] ) );
	}

	public ISecureSysCluster updateSysCluster( ISecureAuthorization Authorization,
		ISecureSysCluster iBuff )
	{
		SecureBuffSysCluster Buff = (SecureBuffSysCluster)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		SecureBuffSysCluster existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSysCluster",
				"Existing record not found",
				"Existing record not found",
				"SysCluster",
				"SysCluster",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSysCluster",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		SecureBuffSysClusterByClusterIdxKey existingKeyClusterIdx = (SecureBuffSysClusterByClusterIdxKey)schema.getSecureBuffFactory().getFactorySysCluster().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		SecureBuffSysClusterByClusterIdxKey newKeyClusterIdx = (SecureBuffSysClusterByClusterIdxKey)schema.getSecureBuffFactory().getFactorySysCluster().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSysCluster",
						"Container",
						"Container",
						"SysClusterCluster",
						"SysClusterCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, SecureBuffSysCluster > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByClusterIdx.get( existingKeyClusterIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByClusterIdx.containsKey( newKeyClusterIdx ) ) {
			subdict = dictByClusterIdx.get( newKeyClusterIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSysCluster >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteSysCluster( ISecureAuthorization Authorization,
		ISecureSysCluster iBuff )
	{
		final String S_ProcName = "SecureRamSysClusterTable.deleteSysCluster() ";
		SecureBuffSysCluster Buff = (SecureBuffSysCluster)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		SecureBuffSysCluster existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSysCluster",
				pkey );
		}
		SecureBuffSysClusterByClusterIdxKey keyClusterIdx = (SecureBuffSysClusterByClusterIdxKey)schema.getSecureBuffFactory().getFactorySysCluster().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, SecureBuffSysCluster > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteSysClusterByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffSysCluster cur;
		LinkedList<SecureBuffSysCluster> matchSet = new LinkedList<SecureBuffSysCluster>();
		Iterator<SecureBuffSysCluster> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSysCluster> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSysCluster)(schema.getTableSysCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredSingletonId() ));
			deleteSysCluster( Authorization, cur );
		}
	}

	@Override
	public void deleteSysClusterByClusterIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argClusterId )
	{
		SecureBuffSysClusterByClusterIdxKey key = (SecureBuffSysClusterByClusterIdxKey)schema.getSecureBuffFactory().getFactorySysCluster().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSysClusterByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteSysClusterByClusterIdx( ISecureAuthorization Authorization,
		ISecureSysClusterByClusterIdxKey argKey )
	{
		SecureBuffSysCluster cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSysCluster> matchSet = new LinkedList<SecureBuffSysCluster>();
		Iterator<SecureBuffSysCluster> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSysCluster> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSysCluster)(schema.getTableSysCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredSingletonId() ));
			deleteSysCluster( Authorization, cur );
		}
	}
}
